
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class LogOvertimeHoursController {

    @FXML
    private ComboBox<String> employeeIdComboBox;

    @FXML
    private TextField employeeNameField;

    @FXML
    private TextField departmentField;

    @FXML
    private DatePicker overtimeDatePicker;

    @FXML
    private TextField overtimeHoursField;

    @FXML
    private TextField overtimeRateField;

    @FXML
    private TextField overtimePaymentField;

    @FXML
    private Label messageLabel;

    private Employee selectedEmployee;

    private final ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    // Database Connection
    private Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hrm_database",
                "root",
                ""
        );
    }

    // Initialize
    @FXML
    public void initialize() {

        overtimePaymentField.setEditable(false);
        employeeNameField.setEditable(false);
        departmentField.setEditable(false);

        loadEmployeeList();
    }

    // Load Active Employees
    private void loadEmployeeList() {

        String sql =
                "SELECT EMPLOYEE_ID, EMPLOYEE_NAME, DEPARTMENT " +
                        "FROM HRM_EMPLOYEE WHERE STATUS = 'ACTIVE'";

        employeeList.clear();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee employee = new Employee(
                        rs.getString("EMPLOYEE_ID"),
                        rs.getString("EMPLOYEE_NAME"),
                        rs.getString("DEPARTMENT")
                );

                employeeList.add(employee);
            }

            ObservableList<String> ids =
                    FXCollections.observableArrayList();

            for (Employee employee : employeeList) {
                ids.add(employee.getId());
            }

            employeeIdComboBox.setItems(ids);

            messageLabel.setText(
                    "Employee list loaded successfully."
            );

        } catch (SQLException e) {

            messageLabel.setText(
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // Load Employee Information
    @FXML
    private void loadEmployeeOT() {

        String employeeId = employeeIdComboBox.getValue();

        if (employeeId == null || employeeId.trim().isEmpty()) {

            messageLabel.setText(
                    "Please select an Employee ID."
            );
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

            messageLabel.setText("Employee not found.");
            return;
        }

        employeeNameField.setText(
                selectedEmployee.getName()
        );

        departmentField.setText(
                selectedEmployee.getDepartment()
        );

        messageLabel.setText(
                "Employee information loaded successfully."
        );
    }

    // Validate Fields
    private boolean validateFields() {

        if (selectedEmployee == null) {

            messageLabel.setText(
                    "Please load employee information first."
            );
            return false;
        }

        if (overtimeDatePicker.getValue() == null) {

            messageLabel.setText(
                    "Please select overtime date."
            );
            return false;
        }

        if (overtimeDatePicker.getValue().isAfter(LocalDate.now())) {

            messageLabel.setText(
                    "Overtime date cannot be in the future."
            );
            return false;
        }

        try {

            BigDecimal hours = new BigDecimal(
                    overtimeHoursField.getText().trim()
            );

            BigDecimal rate = new BigDecimal(
                    overtimeRateField.getText().trim()
            );

            if (hours.compareTo(BigDecimal.ZERO) <= 0 ||
                    hours.compareTo(new BigDecimal("24")) > 0) {

                messageLabel.setText(
                        "Hours must be between 0 and 24."
                );
                return false;
            }

            if (rate.compareTo(BigDecimal.ZERO) <= 0) {

                messageLabel.setText(
                        "Hourly rate must be greater than zero."
                );
                return false;
            }

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter valid numeric values."
            );
            return false;
        }

        return true;
    }

    // Calculate Overtime Payment
    @FXML
    private void calculateOvertimeOT() {

        if (!validateFields()) {
            return;
        }

        BigDecimal hours = new BigDecimal(
                overtimeHoursField.getText().trim()
        );

        BigDecimal rate = new BigDecimal(
                overtimeRateField.getText().trim()
        );

        BigDecimal payment = hours.multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        overtimePaymentField.setText(
                payment.toPlainString()
        );

        messageLabel.setText(
                "Overtime payment calculated successfully."
        );
    }

    // Save Overtime Record
    @FXML
    private void saveOvertimeOT() {

        if (!validateFields()) {
            return;
        }

        BigDecimal hours = new BigDecimal(
                overtimeHoursField.getText().trim()
        );

        BigDecimal rate = new BigDecimal(
                overtimeRateField.getText().trim()
        );

        BigDecimal payment = hours.multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        String sql =
                "INSERT INTO HRM_OVERTIME " +
                        "(EMPLOYEE_ID, OVERTIME_DATE, OVERTIME_HOURS, " +
                        "HOURLY_RATE, OVERTIME_PAYMENT, STATUS) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, selectedEmployee.getId());

            ps.setDate(2, java.sql.Date.valueOf(
                    overtimeDatePicker.getValue()
            ));

            ps.setBigDecimal(3, hours);
            ps.setBigDecimal(4, rate);
            ps.setBigDecimal(5, payment);
            ps.setString(6, "PENDING");

            int result = ps.executeUpdate();

            if (result > 0) {

                messageLabel.setText(
                        "Overtime record saved successfully!"
                );

                clearFieldsOT();
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOT() {

        employeeIdComboBox.setValue(null);

        employeeNameField.clear();
        departmentField.clear();

        overtimeDatePicker.setValue(null);

        overtimeHoursField.clear();
        overtimeRateField.clear();
        overtimePaymentField.clear();

        selectedEmployee = null;

        messageLabel.setText("Fields cleared.");
    }

    // Employee Model Class
    public static class Employee {

        private final String id;
        private final String name;
        private final String department;

        public Employee(String id, String name, String department) {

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
}
