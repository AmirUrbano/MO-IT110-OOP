/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorphpayroll_OOP;
import model.Employee;
import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.logging.Level;

public class PayrollProcessor {
    private static final Logger logger = Logger.getLogger(PayrollProcessor.class.getName());
    private AttendanceProcessor attendanceProcessor = AttendanceProcessor.getInstance();
    private EmployeeDetails employeeDetails = new EmployeeDetails();

    public void processMonthlyPayroll(String employeeId, int month) {
        // Validation
        if (!ValidationUtils.isValidEmployeeId(employeeId)) {
            throw new IllegalArgumentException("Invalid employee ID format: " + employeeId);
        }
        if (!ValidationUtils.isValidMonth(month)) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }

        try {
            attendanceProcessor.loadAttendance(Config.ATTENDANCE_FILE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to load attendance data", e);
            throw new RuntimeException("Failed to load attendance data: " + e.getMessage());
        }

        Employee employee = employeeDetails.findEmployeeById(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found with ID: " + employeeId);
        }

        employee.calculateContributions();

        System.out.println("\nMonth of " + getMonthName(month) + ":");
        System.out.println("Employee: " + employee.getFirstName() + " " + employee.getLastName());
        System.out.println("========================================");

        LocalDate startOfMonth = LocalDate.of(2024, month, 1);
        LocalDate endOfMonth = startOfMonth.withDayOfMonth(startOfMonth.lengthOfMonth());
            // accumulators 
        double totalMonthlyGrossSalary = 0;
        double totalLateDeductions = 0;
        int totalLateDays = 0;

        int weekCount = 1;
        LocalDate currentWeekStart = startOfMonth.with(WeekFields.of(Locale.getDefault()).getFirstDayOfWeek());
            
        // processing loop
        while (!currentWeekStart.isAfter(endOfMonth)) {
            LocalDate currentWeekEnd = currentWeekStart.plusDays(6);
         // Ensure the dates stay within the specific month boundary   
            LocalDate effectiveStart = currentWeekStart.isBefore(startOfMonth) ? startOfMonth : currentWeekStart;
            LocalDate effectiveEnd = currentWeekEnd.isAfter(endOfMonth) ? endOfMonth : currentWeekEnd;

        double totalHoursWorked = attendanceProcessor.getHoursWorked(employeeId, effectiveStart, effectiveEnd);

        // Skip weeks with no work, but increment dates
        if (totalHoursWorked <= 0) {
            currentWeekStart = currentWeekStart.plusDays(7);
            continue;
        }

        int totalMinutesLate = attendanceProcessor.getMinutesLate(employeeId, effectiveStart, effectiveEnd);
        int daysLate = attendanceProcessor.getDaysLate(employeeId, effectiveStart, effectiveEnd);

        // MODIFIED: Gross Calculation Logic
        double overtimeHours = Math.max(totalHoursWorked - Config.STANDARD_WORK_HOURS, 0);
        double regularHours = Math.min(totalHoursWorked, Config.STANDARD_WORK_HOURS);

        double weeklyGross = (regularHours * employee.getHourlyRate()) + 
                             (overtimeHours * employee.getHourlyRate() * Config.OVERTIME_MULTIPLIER);
        
        // MODIFIED: Calculate Late Deduction strictly for the week
        double weeklyLateDeduction = totalMinutesLate * (employee.getHourlyRate() / 60);

        // MODIFIED: We no longer calculate SSS/Tax inside the loop to avoid the "Weekly Bug"
        // We only show the Gross and Lates in the weekly breakdown
        displayWeeklyReport(weekCount, effectiveStart, effectiveEnd, regularHours, overtimeHours, 
                            totalHoursWorked, daysLate, totalMinutesLate, weeklyGross, weeklyLateDeduction,
                            0, 0, 0, 0, (weeklyGross - weeklyLateDeduction));

        // Accumulate values for the final monthly summary
        totalMonthlyGrossSalary += weeklyGross;
        totalLateDeductions += weeklyLateDeduction;
        totalLateDays += daysLate;

        currentWeekStart = currentWeekStart.plusDays(7);
        weekCount++;
    }

    // 2. MODIFIED: CALCULATE MONTHLY DEDUCTIONS (After the Loop)
    // We calculate these ONCE per month using the total monthly gross accumulated above
    double totalSSS = employee.calculateSSS();
    double totalPhilHealth = employee.calculatePhilHealth();
    double totalPagIbig = employee.calculatePagIbig();

    // MODIFIED: Pass the ACTUAL total monthly gross to get the correct tax bracket
    double totalWithholdingTax = employee.calculateWithholdingTax(totalMonthlyGrossSalary);

    // 3. MODIFIED: FINAL NET SALARY CALCULATION
    double totalMonthlyNetSalary = totalMonthlyGrossSalary - totalLateDeductions - 
                                   totalSSS - totalPhilHealth - totalPagIbig - totalWithholdingTax;

    // 4. DISPLAY SUMMARY
    displayMonthlySummary(totalMonthlyGrossSalary, totalLateDeductions, totalSSS, 
                          totalPhilHealth, totalPagIbig, totalWithholdingTax, 
                          totalLateDays, totalMonthlyNetSalary);
}

    private void displayWeeklyReport(int weekCount, LocalDate start, LocalDate end, 
                                   double regularHours, double overtimeHours, double totalHours,
                                   int daysLate, int minutesLate, double grossSalary, 
                                   double lateDeductions, double sss, double philHealth, 
                                   double pagIbig, double tax, double netSalary) {
        System.out.println("\n----------------------------------------");
        System.out.printf("WEEK %d: %s - %s\n", weekCount, formatDate(start), formatDate(end));
        System.out.println("----------------------------------------");
        System.out.printf("-> Regular Hours Worked: %.2f\n", regularHours);
        System.out.printf("-> Overtime Hours: %.2f\n", overtimeHours);
        System.out.printf("-> Total Hours Worked: %.2f\n", totalHours);
        System.out.printf("-> Days Late: %d\n", daysLate);
        System.out.printf("-> Minutes Late: %d\n", minutesLate);
        System.out.printf("-> Gross Salary: PHP %.2f\n", grossSalary);
        System.out.printf("-> Late Deductions: PHP %.2f\n", lateDeductions);
        System.out.printf("-> SSS Deduction: PHP %.2f\n", sss);
        System.out.printf("-> PhilHealth Deduction: PHP %.2f\n", philHealth);
        System.out.printf("-> Pag-IBIG Deduction: PHP %.2f\n", pagIbig);
        System.out.printf("-> Withholding Tax: PHP %.2f\n", tax);
        System.out.printf("-> Net Salary: PHP %.2f\n", netSalary);
    }

    private void displayMonthlySummary(double grossSalary, double lateDeductions, double sss,
                                     double philHealth, double pagIbig, double tax,
                                     int lateDays, double netSalary) {
        System.out.println("\n========================================");
        System.out.println("TOTAL MONTHLY SUMMARY:");
        System.out.printf("-> Total Gross Salary: PHP %.2f\n", grossSalary);
        System.out.printf("-> Total Late Deductions: PHP %.2f\n", lateDeductions);
        System.out.printf("-> Total SSS Deduction: PHP %.2f\n", sss);
        System.out.printf("-> Total PhilHealth Deduction: PHP %.2f\n", philHealth);
        System.out.printf("-> Total Pag-IBIG Deduction: PHP %.2f\n", pagIbig);
        System.out.printf("-> Total Withholding Tax: PHP %.2f\n", tax);
        System.out.printf("-> Total Days Late: %d\n", lateDays);
        System.out.printf("-> Total Net Salary: PHP %.2f\n", netSalary);
        System.out.println("========================================");
    }

    private String getMonthName(int month) {
        return LocalDate.of(2024, month, 1).getMonth().getDisplayName(
            java.time.format.TextStyle.FULL, Locale.ENGLISH);
    }

    private String formatDate(LocalDate date) {
        return date.format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy"));
    }

}


