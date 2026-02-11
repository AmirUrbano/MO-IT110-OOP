/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorphpayroll_OOP;

import model.EmployeeStatus;
import model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.io.*;

public class EmployeeDetails {
    private static final String CSV_FILE_PATH = "employees.csv";
    private static final Logger logger = Logger.getLogger(EmployeeDetails.class.getName());
    private List<Employee> employeeList;

    public EmployeeDetails() {
        employeeList = new ArrayList<>();
        File csv = new File(CSV_FILE_PATH);
        
        if (csv.exists()) {
            loadEmployeesFromCSV(CSV_FILE_PATH);
        } else { 
            logger.warning("employees.csv not found. Starting with empty database.");
        }
    }
    
    // Method to load employees from CSV file
   public void loadEmployeesFromCSV(String filePath) {
    employeeList.clear(); 
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        reader.readLine(); // Skip header
        
        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            // Regex: Split by comma but ignore commas inside double quotes
            String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

            if (data.length >= 19) {
                try { // nested try to catch individual row errors
                    for (int i = 0; i < data.length; i++) {
                        data[i] = data[i].replace("\"", "").trim();
                    }

                    Employee emp = EmployeeStatus.createFromCsv(data);
                    
                    employeeList.add(emp);
                } catch (Exception e) {
                    logger.warning("Skipping row: " + data[0] + " due to: " + e.getMessage());
                }
            }
        }
        logger.info("Successfully loaded " + employeeList.size() + " employees.");
    } catch (IOException e) {
        logger.log(Level.SEVERE, "File error: " + e.getMessage());
    }
}

// Add this helper method below to handle "None", "N/A", or empty cells safely
private double parseSafeDouble(String value) {
    if (value == null || value.isEmpty() || value.equalsIgnoreCase("None") || value.equalsIgnoreCase("N/A")) {
        return 0.0;
    }
    return Double.parseDouble(value);
}

    // Method to save all employees to CSV file
   public void saveEmployeesToCSV() {
       if (employeeList == null) {
        logger.warning("Attempted to save a null employee list. Operation cancelled.");
        return; 
    }
   try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE_PATH))) {
        
        // Write the Header (matches your csv.csv exactly)
        writer.println("Employee #,Last Name,First Name,Birthday,Address,Phone Number,SSS #,PhilHealth #,TIN #,Pag-ibig #,Status,Position,Immediate Supervisor,Basic Salary,Rice Subsidy,Phone Allowance,Clothing Allowance,Gross Semi-monthly Rate,Hourly Rate");

        for (Employee emp : employeeList) {
            // NOTE: The %n at the end is crucial for starting a new line
            writer.printf("%s,%s,%s,%s,\"%s\",%s,%s,%s,%s,%s,%s,%s,\"%s\",%.2f,%.2f,%.2f,%.2f,%.2f,%.2f%n",
                emp.getEmployeeId(),      // From Employee.java
                emp.getLastName(),        // From Employee.java
                emp.getFirstName(),       // From Employee.java
                emp.getBirthday(),        // From Employee.java
                emp.getAddress(),         // Wrapped in quotes
                emp.getPhoneNumber(),     // From Employee.java
                emp.getSssNumber(),       // From Employee.java
                emp.getPhilHealth(),      // From Employee.java
                emp.getTinNumber(),       // From Employee.java
                emp.getPagIbig(),         // From Employee.java
                emp.getStatus(),          // From Employee.java
                emp.getPosition(),        // From Employee.java
                emp.getSupervisor(),      // Wrapped in quotes
                emp.getBasicSalary(),     // From Employee.java
                emp.getRiceSubsidy(),     // From Employee.java
                emp.getPhoneAllowance(),  // From Employee.java
                emp.getClothingAllowance(), // From Employee.java
                emp.getGrossSemiMonthlyRate(), // From Employee.java
                emp.getHourlyRate()       // From Employee.java
            );
        }
        logger.info("Successfully saved " + employeeList.size() + " records to CSV.");
    } catch (IOException e) {
        logger.log(Level.SEVERE, "Error saving to CSV", e);
    }
}

    private String quote(String field) {
    if (field == null) return "";   
    if (field.contains(",") || field.contains("\"")) {
        field = field.replace("\"", "\"\"");
        return "\"" + field + "\"";
    }
    return field; // Return as is if no special characters
}
    /// Method to update an employee record
    public boolean updateEmployee(Employee updatedEmployee) {
    if (updatedEmployee == null || updatedEmployee.getEmployeeId() == null) {
        return false;
    }
    
    for (int i = 0; i < employeeList.size(); i++) {
        if (employeeList.get(i).getEmployeeId().equals(updatedEmployee.getEmployeeId())) {
            employeeList.set(i, updatedEmployee);
            saveEmployeesToCSV(); // Save changes to CSV
            logger.info("Updated employee: " + updatedEmployee.getEmployeeId());
            return true;
        }
    }
    return false;
}
   // Method to delete an employee record
public boolean deleteEmployee(String employeeId) {
        // Use a simple iterator or removeIf
        boolean removed = employeeList.removeIf(emp -> emp.getEmployeeId().equals(employeeId));
        if (removed) {
            saveEmployeesToCSV();
            logger.info("Deleted employee: " + employeeId);
        }
        return removed;
    }
    // Method to get the next available employee ID
    public String getNextEmployeeId() {
        int maxId = 10000; 
        for (Employee emp : employeeList) {
            try {
                int id = Integer.parseInt(emp.getEmployeeId());
                if (id > maxId) maxId = id;
            } catch (NumberFormatException e) {
                // Ignore non-numeric IDs
            }
        }
        return String.valueOf(maxId + 1);
    }
    
    public Employee findEmployeeById(String employeeId) {
        for (Employee emp : employeeList) {
            if (emp.getEmployeeId().equals(employeeId)) {
                return emp;
            }
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        return employeeList;
    }
    public boolean addEmployee(Employee employee) {
    for (Employee e : employeeList) {
        if (e.getEmployeeId().equals(employee.getEmployeeId())) {
            return false;
        }
    }
    employeeList.add(employee);
    saveEmployeesToCSV(); // Your centralized saving method
    return true; // Success!
}
}