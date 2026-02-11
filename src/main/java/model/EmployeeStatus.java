/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * This method acts as the "Middleman".It takes the raw data array from the CSV and returns the correct Child Object. 
 * @author Amir
 */
public class EmployeeStatus {


    public static Employee createFromCsv(String[] data) {
        // Index 10 is 'Status' (Regular or Probationary)
        String status = data[10];

        // We clean and parse the numbers here so the GUI doesn't have to.
        // .replace(",", "") handles cases like "90,000.00" which would otherwise crash.
        try {
            double basic   = Double.parseDouble(data[13].replace(",", ""));
            double rice    = Double.parseDouble(data[14].replace(",", ""));
            double phone   = Double.parseDouble(data[15].replace(",", ""));
            double cloth   = Double.parseDouble(data[16].replace(",", ""));
            double semi    = Double.parseDouble(data[17].replace(",", ""));
            double hourly  = Double.parseDouble(data[18].replace(",", ""));

            // This is where we decide which specific class to "instantiate"
            if ("Regular".equalsIgnoreCase(status)) {
                return new RegularEmp(
                    data[0], data[1], data[2], data[3], data[4], data[5], 
                    data[6], data[7], data[8], data[9], data[10], data[11], 
                    data[12], basic, rice, phone, cloth, semi, hourly
                );
            } else {
                // 
                return new ProbationaryEmp(
                    data[0], data[1], data[2], data[3], data[4], data[5], 
                    data[6], data[7], data[8], data[9], data[10], data[11], 
                    data[12], basic, rice, phone, cloth, semi, hourly
                );
            }
        } catch (Exception e) {
            // If the CSV has a row with missing numbers or a bad format, this prevents a crash
            System.err.println("Error processing data for Employee ID: " + data[0] + " - " + e.getMessage());
            return null;
        }
    }
}
