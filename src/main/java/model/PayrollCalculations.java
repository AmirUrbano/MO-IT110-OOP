/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author Amir
 */
public interface PayrollCalculations {
    
    //montly and semi monthly salary
    double calculateGrossSalary(double hoursWorked);
    
    // Overtime calculation 
    double calculateOvertimePay(double overtimeHours);
    
    // Attendance based deduction
    double calculateLateDeduction(int totalMinutesLate);
    
    // government deductions
    double calculateSSS();
    double calculatePhilHealth();
    double calculatePagIbig();
    
    // tax calculations (without the deductions above);
    double calculateWithholdingTax(double taxableIncome);
    
    
}
