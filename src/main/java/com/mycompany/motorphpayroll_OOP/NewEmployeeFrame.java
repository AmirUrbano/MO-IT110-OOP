/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorphpayroll_OOP;

import model.EmployeeStatus;
import model.Employee;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Amir
 */
public class NewEmployeeFrame extends JFrame {
    private MainFrame parentFrame;
    private EmployeeDetails employeeDetails;
    
    // Text Fields 
    private JTextField employeeIdField, lastNameField, firstNameField, birthdayField;
    private JTextField addressField, phoneField, sssField, philHealthField;
    private JTextField tinField, pagIbigField, statusField, positionField;
    private JTextField supervisorField, basicSalaryField, riceSubsidyField;
    private JTextField phoneAllowanceField, clothingAllowanceField;
    private JTextField grossSemiMonthlyField, hourlyRateField;
    private JButton saveBtn, cancelBtn, clearBtn;

    public NewEmployeeFrame(MainFrame parent, EmployeeDetails employeeDetails) {
        this.parentFrame = parent;
        this.employeeDetails = employeeDetails;
        initializeGUI();
        autoGenerateEmployeeId(); // Call auto-generate ID after GUI is initialized
    }

    private void initializeGUI() {
        setTitle("Add New Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        createFormPanel();
        createButtonPanel();

        setSize(600, 700);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
    }

    private void createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Employee Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Employee ID
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Employee ID:"), gbc);
        gbc.gridx = 1;
        employeeIdField = new JTextField(15);
        employeeIdField.setEditable(false); // Make it non-editable
        employeeIdField.setBackground(Color.LIGHT_GRAY); // Gray out the background
        formPanel.add(employeeIdField, gbc);

        // Last Name
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Last Name*:"), gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(15);
        formPanel.add(lastNameField, gbc);

        // First Name
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("First Name*:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(15);
        formPanel.add(firstNameField, gbc);

        // Birthday
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Birthday (MM/DD/YYYY)*:"), gbc);
        gbc.gridx = 1;
        birthdayField = new JTextField(15);
        formPanel.add(birthdayField, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Address*:"), gbc);
        gbc.gridx = 1;
        addressField = new JTextField(15);
        formPanel.add(addressField, gbc);

        // Phone Number
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Phone Number*:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        formPanel.add(phoneField, gbc);

        // SSS Number
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("SSS Number*:"), gbc);
        gbc.gridx = 1;
        sssField = new JTextField(15);
        formPanel.add(sssField, gbc);

        // PhilHealth
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("PhilHealth Number*:"), gbc);
        gbc.gridx = 1;
        philHealthField = new JTextField(15);
        formPanel.add(philHealthField, gbc);

        // TIN
        gbc.gridx = 0; gbc.gridy = 8;
        formPanel.add(new JLabel("TIN*:"), gbc);
        gbc.gridx = 1;
        tinField = new JTextField(15);
        formPanel.add(tinField, gbc);

        // Pag-IBIG
        gbc.gridx = 0; gbc.gridy = 9;
        formPanel.add(new JLabel("Pag-IBIG Number*:"), gbc);
        gbc.gridx = 1;
        pagIbigField = new JTextField(15);
        formPanel.add(pagIbigField, gbc);

        // Status
        gbc.gridx = 0; gbc.gridy = 10;
        formPanel.add(new JLabel("Status*:"), gbc);
        gbc.gridx = 1;
        statusField = new JTextField(15);
        formPanel.add(statusField, gbc);

        // Position
        gbc.gridx = 0; gbc.gridy = 11;
        formPanel.add(new JLabel("Position*:"), gbc);
        gbc.gridx = 1;
        positionField = new JTextField(15);
        formPanel.add(positionField, gbc);

        // Supervisor
        gbc.gridx = 0; gbc.gridy = 12;
        formPanel.add(new JLabel("Supervisor*:"), gbc);
        gbc.gridx = 1;
        supervisorField = new JTextField(15);
        formPanel.add(supervisorField, gbc);

        // Basic Salary
        gbc.gridx = 0; gbc.gridy = 13;
        formPanel.add(new JLabel("Basic Salary*:"), gbc);
        gbc.gridx = 1;
        basicSalaryField = new JTextField(15);
        formPanel.add(basicSalaryField, gbc);

        // Rice Subsidy
        gbc.gridx = 0; gbc.gridy = 14;
        formPanel.add(new JLabel("Rice Subsidy*:"), gbc);
        gbc.gridx = 1;
        riceSubsidyField = new JTextField(15);
        formPanel.add(riceSubsidyField, gbc);

        // Phone Allowance
        gbc.gridx = 0; gbc.gridy = 15;
        formPanel.add(new JLabel("Phone Allowance*:"), gbc);
        gbc.gridx = 1;
        phoneAllowanceField = new JTextField(15);
        formPanel.add(phoneAllowanceField, gbc);

        // Clothing Allowance
        gbc.gridx = 0; gbc.gridy = 16;
        formPanel.add(new JLabel("Clothing Allowance*:"), gbc);
        gbc.gridx = 1;
        clothingAllowanceField = new JTextField(15);
        formPanel.add(clothingAllowanceField, gbc);

        // Gross Semi-Monthly Rate
        gbc.gridx = 0; gbc.gridy = 17;
        formPanel.add(new JLabel("Gross Semi-Monthly Rate*:"), gbc);
        gbc.gridx = 1;
        grossSemiMonthlyField = new JTextField(15);
        formPanel.add(grossSemiMonthlyField, gbc);

        // Hourly Rate
        gbc.gridx = 0; gbc.gridy = 18;
        formPanel.add(new JLabel("Hourly Rate*:"), gbc);
        gbc.gridx = 1;
        hourlyRateField = new JTextField(15);
        formPanel.add(hourlyRateField, gbc);

        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());

        saveBtn = new JButton("Save Employee");
        saveBtn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        saveBtn.setBackground(new Color(40, 167, 69));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(new SaveEmployeeListener());

        clearBtn = new JButton("Clear Form");
        clearBtn.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        clearBtn.addActionListener(e -> clearForm());

        cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(cancelBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }
    private void autoGenerateEmployeeId() {
        String nextId = employeeDetails.getNextEmployeeId();
        employeeIdField.setText(nextId);
    }

    private void clearForm() {
        employeeIdField.setText("");
        lastNameField.setText("");
        firstNameField.setText("");
        birthdayField.setText("");
        addressField.setText("");
        phoneField.setText("");
        sssField.setText("");
        philHealthField.setText("");
        tinField.setText("");
        pagIbigField.setText("");
        statusField.setText("");
        positionField.setText("");
        supervisorField.setText("");
        basicSalaryField.setText("");
        riceSubsidyField.setText("");
        phoneAllowanceField.setText("");
        clothingAllowanceField.setText("");
        grossSemiMonthlyField.setText("");
        hourlyRateField.setText("");
    }

    private class SaveEmployeeListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                // Validate required fields
                if (employeeIdField.getText().trim().isEmpty() ||
                    lastNameField.getText().trim().isEmpty() ||
                    firstNameField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(NewEmployeeFrame.this,
                        "Employee ID, Last Name, and First Name are required",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validate Employee ID format
                String employeeId = employeeIdField.getText().trim();
                if (!ValidationUtils.isValidEmployeeId(employeeId)) {
                    JOptionPane.showMessageDialog(NewEmployeeFrame.this,
                        "Employee ID must be 5 digits (e.g., 10035)",
                        "Invalid Employee ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }



                // Create new employee
                String[] data = {
                     employeeIdField.getText().trim(),       // [0]
                lastNameField.getText().trim(),         // [1]
                firstNameField.getText().trim(),        // [2]
                birthdayField.getText().trim(),         // [3]
                addressField.getText().trim(),          // [4]
                phoneField.getText().trim(),            // [5]
                sssField.getText().trim(),              // [6]
                philHealthField.getText().trim(),       // [7]
                tinField.getText().trim(),              // [8]
                pagIbigField.getText().trim(),          // [9]
                statusField.getText().trim(),           // [10] Status (Regular/Probationary)
                positionField.getText().trim(),         // [11]
                supervisorField.getText().trim(),       // [12]
                basicSalaryField.getText().trim(),      // [13]
                riceSubsidyField.getText().trim(),      // [14]
                phoneAllowanceField.getText().trim(),   // [15]
                clothingAllowanceField.getText().trim(),// [16]
                grossSemiMonthlyField.getText().trim(), // [17]
                 hourlyRateField.getText().trim()        // [18]
                };

// 2. Use the helper class instead of 'new Employee'
// This one line creates the correct RegularEmployee or ProbationaryEmployee
Employee newEmployee = EmployeeStatus.createFromCsv(data);

                // Add to employee list
              boolean success = employeeDetails.addEmployee(newEmployee);
                
                if (success) {
                    parentFrame.refreshTable();
                    JOptionPane.showMessageDialog(NewEmployeeFrame.this, "Employee Added Successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(NewEmployeeFrame.this, "Failed to add employee. ID may already exist.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(NewEmployeeFrame.this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(NewEmployeeFrame.this, "Error: " + ex.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE);
            }
        }  

        private double parseDouble(String text, String fieldName) {
            if (text.trim().isEmpty()) return 0.0;
            try {
                double value = Double.parseDouble(text.trim());
                if (value < 0) throw new NumberFormatException(fieldName + " cannot be negative");
                return value;
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Invalid number for " + fieldName);
            }
        }
    }
    }