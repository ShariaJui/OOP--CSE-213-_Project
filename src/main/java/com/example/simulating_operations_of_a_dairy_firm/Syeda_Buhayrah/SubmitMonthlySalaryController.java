
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SubmitMonthlySalaryController {

    @FXML
    private ComboBox<String> employeeIdComboBox;

    @FXML
    private TextField employeeNameField;

    @FXML
    private TextField departmentField;

    @FXML
    private TextField baseSalaryField;

    @FXML
    private TextField overtimeHoursField;

    @FXML
    private TextField overtimeRateField;

    @FXML
    private TextField deductionField;

    @FXML
    private TextField totalSalaryField;

    @FXML
    private ComboBox<String> approvalStatusComboBox;

    @FXML
    private Label messageLabel;

    private Employee selectedEmployee;

    private final ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    private final ObservableList<SalaryRecord> salaryList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Employee ID Options
        employeeList.addAll(

                new Employee("EMP-101", "Rahim Ahmed",
                        "Production"),

                new Employee("EMP-102", "Karim Hasan",
                        "Quality Control"),

                new Employee("EMP-103", "Nusrat Jahan",
                        "Sales"),

                new Employee("EMP-104", "Sadia Akter",
                        "Accounts"),

                new Employee("EMP-105", "Tanvir Islam",
                        "Production")
        );

        ObservableList<String> employeeIds =
                FXCollections.observableArrayList();

        for (Employee employee : employeeList) {
            employeeIds.add(employee.getId());
        }

        employeeIdComboBox.setItems(employeeIds);

        // Approval Status
        approvalStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "PENDING",
                        "APPROVED",
                        "REJECTED"
                )
        );

        approvalStatusComboBox.setValue("PENDING");

        clearEmployeeDetails();
    }

    // Load Employee Information
    @FXML
    private void loadEmployeeSM() {

        String employeeId = employeeIdComboBox.getValue();

        if (employeeId == null || employeeId.isEmpty()) {

            messageLabel.setText(
                    "Please select an Employee ID.");
            return;
        }

        selectedEmployee = null;

        for (Employee employee : employeeList) {

            if (employee.getId().equals(employeeId)) {

                selectedEmployee = employee;
                break;
            }
        }

        if (selectedEmployee == null) {

            clearEmployeeDetails();

            messageLabel.setText("Employee not found.");
            return;
        }

        // Display Employee Information
        employeeNameField.setText(
                selectedEmployee.getName());

        departmentField.setText(
                selectedEmployee.getDepartment());

        messageLabel.setText(
                "Employee information loaded successfully.");
    }

    // Validate Salary Information
    private boolean validateFields() {

        if (selectedEmployee == null) {

            messageLabel.setText(
                    "Please load employee information first.");
            return false;
        }

        try {

            double baseSalary =
                    Double.parseDouble(baseSalaryField.getText().trim());

            double overtimeHours =
                    Double.parseDouble(overtimeHoursField.getText().trim());

            double overtimeRate =
                    Double.parseDouble(overtimeRateField.getText().trim());

            double deduction =
                    Double.parseDouble(deductionField.getText().trim());

            if (baseSalary <= 0) {

                messageLabel.setText(
                        "Base salary must be greater than zero.");
                return false;
            }

            if (overtimeHours < 0 || overtimeRate < 0) {

                messageLabel.setText(
                        "Overtime hours and rate cannot be negative.");
                return false;
            }

            if (deduction < 0) {

                messageLabel.setText(
                        "Deduction cannot be negative.");
                return false;
            }

            double overtimePayment =
                    overtimeHours * overtimeRate;

            double totalSalary =
                    baseSalary + overtimePayment - deduction;

            if (totalSalary < 0) {

                messageLabel.setText(
                        "Total salary cannot be negative.");
                return false;
            }

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter valid numeric salary values.");
            return false;
        }

        return true;
    }

    // Calculate Monthly Salary
    @FXML
    private void calculateSalarySM() {

        if (!validateFields()) {
            return;
        }

        double baseSalary =
                Double.parseDouble(baseSalaryField.getText().trim());

        double overtimeHours =
                Double.parseDouble(overtimeHoursField.getText().trim());

        double overtimeRate =
                Double.parseDouble(overtimeRateField.getText().trim());

        double deduction =
                Double.parseDouble(deductionField.getText().trim());

        double overtimePayment =
                overtimeHours * overtimeRate;

        double totalSalary =
                baseSalary + overtimePayment - deduction;

        totalSalaryField.setText(
                String.format("%.2f", totalSalary));

        messageLabel.setText(
                "Monthly salary calculated successfully.");
    }

    // Submit Monthly Salary
    @FXML
    private void submitSalarySM() {

        if (!validateFields()) {
            return;
        }

        if (totalSalaryField.getText().trim().isEmpty()) {

            calculateSalarySM();

            if (totalSalaryField.getText().trim().isEmpty()) {
                return;
            }
        }

        double baseSalary =
                Double.parseDouble(baseSalaryField.getText().trim());

        double overtimeHours =
                Double.parseDouble(overtimeHoursField.getText().trim());

        double overtimeRate =
                Double.parseDouble(overtimeRateField.getText().trim());

        double deduction =
                Double.parseDouble(deductionField.getText().trim());

        double totalSalary =
                Double.parseDouble(totalSalaryField.getText().trim());

        // Create Salary Record
        SalaryRecord salaryRecord = new SalaryRecord(
                selectedEmployee.getId(),
                selectedEmployee.getName(),
                selectedEmployee.getDepartment(),
                baseSalary,
                overtimeHours,
                overtimeRate,
                deduction,
                totalSalary,
                "PENDING"
        );

        // Add Salary Record to List
        salaryList.add(salaryRecord);

        approvalStatusComboBox.setValue("PENDING");

        messageLabel.setText(
                "Monthly salary submitted successfully for Finance Department approval!");

        // Display Submitted Salary Information
        System.out.println("===== MONTHLY SALARY RECORD =====");

        System.out.println("Employee ID: " +
                salaryRecord.getEmployeeId());

        System.out.println("Employee Name: " +
                salaryRecord.getEmployeeName());

        System.out.println("Department: " +
                salaryRecord.getDepartment());

        System.out.println("Base Salary: " +
                salaryRecord.getBaseSalary());

        System.out.println("Overtime Hours: " +
                salaryRecord.getOvertimeHours());

        System.out.println("Overtime Payment: " +
                salaryRecord.getOvertimeHours()
                        * salaryRecord.getOvertimeRate());

        System.out.println("Deductions: " +
                salaryRecord.getDeduction());

        System.out.println("Total Salary: " +
                salaryRecord.getTotalSalary());

        System.out.println("Approval Status: " +
                salaryRecord.getApprovalStatus());

        System.out.println("================================");

        selectedEmployee = null;

        employeeIdComboBox.setValue(null);

        clearEmployeeDetails();

        approvalStatusComboBox.setValue("PENDING");
    }

    // Clear Employee Details
    private void clearEmployeeDetails() {

        employeeNameField.clear();
        departmentField.clear();
        baseSalaryField.clear();
        overtimeHoursField.clear();
        overtimeRateField.clear();
        deductionField.clear();
        totalSalaryField.clear();

    }

    // Clear All Fields
    @FXML
    private void clearFieldsSM() {

        employeeIdComboBox.setValue(null);

        selectedEmployee = null;

        clearEmployeeDetails();

        approvalStatusComboBox.setValue("PENDING");

        messageLabel.setText("");
    }

    // Employee Model Class
    public static class Employee {

        private final String id;
        private final String name;
        private final String department;

        public Employee(String id, String name,
                        String department) {

            this.id = id;
            this.name = name;
            this.department = department;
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
    }

    // Salary Record Model Class
    public static class SalaryRecord {

        private final String employeeId;
        private final String employeeName;
        private final String department;
        private final double baseSalary;
        private final double overtimeHours;
        private final double overtimeRate;
        private final double deduction;
        private final double totalSalary;
        private final String approvalStatus;

        public SalaryRecord(String employeeId,
                            String employeeName,
                            String department,
                            double baseSalary,
                            double overtimeHours,
                            double overtimeRate,
                            double deduction,
                            double totalSalary,
                            String approvalStatus) {

            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.department = department;
            this.baseSalary = baseSalary;
            this.overtimeHours = overtimeHours;
            this.overtimeRate = overtimeRate;
            this.deduction = deduction;
            this.totalSalary = totalSalary;
            this.approvalStatus = approvalStatus;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public String getDepartment() {
            return department;
        }

        public double getBaseSalary() {
            return baseSalary;
        }

        public double getOvertimeHours() {
            return overtimeHours;
        }

        public double getOvertimeRate() {
            return overtimeRate;
        }

        public double getDeduction() {
            return deduction;
        }

        public double getTotalSalary() {
            return totalSalary;
        }

        public String getApprovalStatus() {
            return approvalStatus;
        }
    }
}
