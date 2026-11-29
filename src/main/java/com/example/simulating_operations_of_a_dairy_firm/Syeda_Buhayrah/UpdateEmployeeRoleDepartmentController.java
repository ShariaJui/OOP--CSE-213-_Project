
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UpdateEmployeeRoleDepartmentController {

    @FXML
    private TextField employeeIdField;

    @FXML
    private TextField employeeNameField;

    @FXML
    private TextField currentDepartmentField;

    @FXML
    private ComboBox<String> departmentComboBox;

    @FXML
    private TextField currentRoleField;

    @FXML
    private TextField newRoleField;

    @FXML
    private TextField currentShiftField;

    @FXML
    private ComboBox<String> shiftComboBox;

    @FXML
    private Label messageLabel;

    private Employee selectedEmployee;

    private final ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Department options
        departmentComboBox.setItems(
                FXCollections.observableArrayList(
                        "Production",
                        "Quality Control",
                        "Sales",
                        "Accounts",
                        "Human Resources",
                        "Distribution"
                )
        );

        // Shift options
        shiftComboBox.setItems(
                FXCollections.observableArrayList(
                        "Morning Shift",
                        "Evening Shift",
                        "Night Shift"
                )
        );

        // Sample employee records
        employeeList.addAll(
                new Employee("EMP-101", "Rahim Ahmed",
                        "Production", "Production Manager", "Morning Shift"),

                new Employee("EMP-102", "Karim Hasan",
                        "Quality Control", "Quality Inspector", "Evening Shift"),

                new Employee("EMP-103", "Nusrat Jahan",
                        "Sales", "Sales Executive", "Morning Shift"),

                new Employee("EMP-104", "Sadia Akter",
                        "Accounts", "Accountant", "Night Shift"),

                new Employee("EMP-105", "Tanvir Islam",
                        "Production", "Machine Operator", "Evening Shift")
        );

        clearEmployeeDetails();
    }

    // Search employee using Employee ID
    @FXML
    private void searchEmployeeOA() {

        String employeeId = employeeIdField.getText().trim();

        if (employeeId.isEmpty()) {
            messageLabel.setText("Please enter an Employee ID.");
            return;
        }

        selectedEmployee = null;

        for (Employee employee : employeeList) {
            if (employee.getId().equalsIgnoreCase(employeeId)) {
                selectedEmployee = employee;
                break;
            }
        }

        if (selectedEmployee == null) {
            clearEmployeeDetails();
            messageLabel.setText("Employee not found.");
            return;
        }

        // Display current employee information
        employeeNameField.setText(selectedEmployee.getName());
        currentDepartmentField.setText(
                selectedEmployee.getDepartment()
        );
        currentRoleField.setText(selectedEmployee.getRole());
        currentShiftField.setText(selectedEmployee.getShift());

        // Set existing values as initial selections
        departmentComboBox.setValue(
                selectedEmployee.getDepartment()
        );

        newRoleField.setText(selectedEmployee.getRole());

        shiftComboBox.setValue(
                selectedEmployee.getShift()
        );

        messageLabel.setText("Employee found successfully.");
    }

    // Update employee information
    @FXML
    private void updateEmployeeOA() {

        if (selectedEmployee == null) {
            messageLabel.setText(
                    "Please search for an employee first."
            );
            return;
        }

        String newDepartment = departmentComboBox.getValue();
        String newRole = newRoleField.getText().trim();
        String newShift = shiftComboBox.getValue();

        if (newDepartment == null ||
                newRole.isEmpty() ||
                newShift == null) {

            messageLabel.setText(
                    "Please complete all update fields."
            );
            return;
        }

        // Update employee information
        selectedEmployee.setDepartment(newDepartment);
        selectedEmployee.setRole(newRole);
        selectedEmployee.setShift(newShift);

        // Refresh current information
        currentDepartmentField.setText(newDepartment);
        currentRoleField.setText(newRole);
        currentShiftField.setText(newShift);

        messageLabel.setText(
                "Employee information updated successfully!"
        );

        System.out.println("===== UPDATED EMPLOYEE DETAILS =====");
        System.out.println("Employee ID: " + selectedEmployee.getId());
        System.out.println("Employee Name: " + selectedEmployee.getName());
        System.out.println("New Department: " + selectedEmployee.getDepartment());
        System.out.println("New Job Title: " + selectedEmployee.getRole());
        System.out.println("New Shift: " + selectedEmployee.getShift());
        System.out.println("====================================");
    }

    // Clear employee information
    private void clearEmployeeDetails() {

        employeeNameField.clear();
        currentDepartmentField.clear();
        currentRoleField.clear();
        currentShiftField.clear();

        departmentComboBox.setValue(null);
        newRoleField.clear();
        shiftComboBox.setValue(null);
    }

    // Employee model class
    public static class Employee {

        private final String id;
        private final String name;
        private String department;
        private String role;
        private String shift;

        public Employee(String id, String name, String department,
                        String role, String shift) {

            this.id = id;
            this.name = name;
            this.department = department;
            this.role = role;
            this.shift = shift;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getShift() {
            return shift;
        }

        public void setShift(String shift) {
            this.shift = shift;
        }
    }
}
