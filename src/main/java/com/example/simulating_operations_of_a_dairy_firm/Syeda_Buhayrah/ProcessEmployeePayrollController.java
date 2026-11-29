
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

public class ProcessEmployeePayrollController {

    @FXML
    private TextField monthField;

    @FXML
    private TextField employeeIdField;

    @FXML
    private TableView<Payroll> payrollTable;

    @FXML
    private TableColumn<Payroll, Integer> salaryIdColumn;

    @FXML
    private TableColumn<Payroll, String> employeeIdColumn;

    @FXML
    private TableColumn<Payroll, String> employeeNameColumn;

    @FXML
    private TableColumn<Payroll, BigDecimal> baseSalaryColumn;

    @FXML
    private TableColumn<Payroll, BigDecimal> overtimeColumn;

    @FXML
    private TableColumn<Payroll, BigDecimal> deductionColumn;

    @FXML
    private TableColumn<Payroll, BigDecimal> netSalaryColumn;

    @FXML
    private TableColumn<Payroll, String> statusColumn;

    @FXML
    private TextField selectedNameField;

    @FXML
    private TextField selectedBaseSalaryField;

    @FXML
    private TextField selectedOvertimeField;

    @FXML
    private TextField selectedDeductionField;

    @FXML
    private TextField selectedNetSalaryField;

    @FXML
    private Label messageLabel;

    private final ObservableList<Payroll> payrollList =
            FXCollections.observableArrayList();

    private Payroll selectedPayroll;

    // Database Connection
    private Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hrm_database",
                "root",
                ""
        );
    }

    // Initialize Controller
    @FXML
    public void initialize() {

        salaryIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("salaryId")
        );

        employeeIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("employeeId")
        );

        employeeNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("employeeName")
        );

        baseSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("baseSalary")
        );

        overtimeColumn.setCellValueFactory(
                new PropertyValueFactory<>("overtimePayment")
        );

        deductionColumn.setCellValueFactory(
                new PropertyValueFactory<>("deduction")
        );

        netSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("netSalary")
        );

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        payrollTable.setItems(payrollList);

        // Select payroll record from table
        payrollTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    selectedPayroll = newValue;

                    if (newValue != null) {
                        displayPayrollDetails(newValue);
                    } else {
                        clearPayrollDetails();
                    }
                });

        clearPayrollDetails();
    }

    // Load Monthly Payroll Records
    @FXML
    private void loadPayrollPR() {

        String monthText = monthField.getText().trim();

        if (monthText.isEmpty()) {

            messageLabel.setText(
                    "Please enter payroll month (YYYY-MM)."
            );
            return;
        }

        YearMonth yearMonth;

        try {

            yearMonth = YearMonth.parse(monthText);

        } catch (DateTimeParseException e) {

            messageLabel.setText(
                    "Invalid month. Use YYYY-MM format."
            );
            return;
        }

        String employeeId = employeeIdField.getText().trim();

        String sql =
                "SELECT s.SALARY_ID, s.EMPLOYEE_ID, " +
                        "e.EMPLOYEE_NAME, s.BASE_SALARY, " +
                        "s.OVERTIME_PAYMENT, s.DEDUCTION, " +
                        "s.NET_SALARY, s.STATUS " +
                        "FROM HRM_SALARY s " +
                        "INNER JOIN HRM_EMPLOYEE e " +
                        "ON s.EMPLOYEE_ID = e.EMPLOYEE_ID " +
                        "WHERE s.SALARY_MONTH BETWEEN ? AND ? " +
                        "AND (? = '' OR s.EMPLOYEE_ID = ?) " +
                        "ORDER BY s.SALARY_ID";

        payrollList.clear();
        selectedPayroll = null;
        clearPayrollDetails();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(
                    yearMonth.atDay(1)
            ));

            ps.setDate(2, java.sql.Date.valueOf(
                    yearMonth.atEndOfMonth()
            ));

            ps.setString(3, employeeId);
            ps.setString(4, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Payroll payroll = new Payroll(

                            rs.getInt("SALARY_ID"),

                            rs.getString("EMPLOYEE_ID"),

                            rs.getString("EMPLOYEE_NAME"),

                            getDecimal(rs, "BASE_SALARY"),

                            getDecimal(rs, "OVERTIME_PAYMENT"),

                            getDecimal(rs, "DEDUCTION"),

                            getDecimal(rs, "NET_SALARY"),

                            rs.getString("STATUS")
                    );

                    payrollList.add(payroll);
                }
            }

            if (payrollList.isEmpty()) {

                messageLabel.setText(
                        "No payroll records found for the selected month."
                );

            } else {

                messageLabel.setText(
                        payrollList.size() +
                                " payroll records loaded successfully."
                );
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // Read Decimal Values Safely
    private BigDecimal getDecimal(
            ResultSet rs, String columnName) throws SQLException {

        BigDecimal value = rs.getBigDecimal(columnName);

        return value == null ? BigDecimal.ZERO : value;
    }

    // Display Selected Payroll Details
    private void displayPayrollDetails(Payroll payroll) {

        selectedNameField.setText(payroll.getEmployeeName());

        selectedBaseSalaryField.setText(
                payroll.getBaseSalary().toPlainString()
        );

        selectedOvertimeField.setText(
                payroll.getOvertimePayment().toPlainString()
        );

        selectedDeductionField.setText(
                payroll.getDeduction().toPlainString()
        );

        // Calculate final salary
        BigDecimal netSalary = calculateNetSalary(payroll);

        selectedNetSalaryField.setText(
                netSalary.toPlainString()
        );

        messageLabel.setText(
                "Payroll record selected successfully."
        );
    }

    // Calculate Final Net Salary
    private BigDecimal calculateNetSalary(Payroll payroll) {

        return payroll.getBaseSalary()
                .add(payroll.getOvertimePayment())
                .subtract(payroll.getDeduction())
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Approve Payroll
    @FXML
    private void approvePayrollPR() {

        if (selectedPayroll == null) {

            messageLabel.setText(
                    "Please select a payroll record first."
            );
            return;
        }

        if (!"PENDING".equalsIgnoreCase(
                selectedPayroll.getStatus())) {

            messageLabel.setText(
                    "Only pending payroll records can be approved."
            );
            return;
        }

        BigDecimal finalSalary =
                calculateNetSalary(selectedPayroll);

        if (finalSalary.compareTo(BigDecimal.ZERO) < 0) {

            messageLabel.setText(
                    "Invalid payroll: deduction exceeds total earnings."
            );
            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Approve Payroll");

        alert.setHeaderText("Confirm Payroll Approval");

        alert.setContentText(
                "Employee: " + selectedPayroll.getEmployeeName() +
                        "\nFinal Net Salary: " + finalSalary +
                        "\n\nDo you want to approve this payroll?"
        );

        if (alert.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {

            return;
        }

        String sql =
                "UPDATE HRM_SALARY SET " +
                        "NET_SALARY = ?, STATUS = 'APPROVED' " +
                        "WHERE SALARY_ID = ? AND STATUS = 'PENDING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, finalSalary);

            ps.setInt(2, selectedPayroll.getSalaryId());

            int result = ps.executeUpdate();

            if (result > 0) {

                selectedPayroll.setNetSalary(finalSalary);

                selectedPayroll.setStatus("APPROVED");

                payrollTable.refresh();

                displayPayrollDetails(selectedPayroll);

                messageLabel.setText(
                        "Payroll approved successfully! " +
                                "Final salary: " + finalSalary
                );

            } else {

                messageLabel.setText(
                        "Payroll was already processed or not found."
                );

                loadPayrollPR();
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Approval Error: " + e.getMessage()
            );
        }
    }

    // Reject Payroll
    @FXML
    private void rejectPayrollPR() {

        if (selectedPayroll == null) {

            messageLabel.setText(
                    "Please select a payroll record first."
            );
            return;
        }

        if (!"PENDING".equalsIgnoreCase(
                selectedPayroll.getStatus())) {

            messageLabel.setText(
                    "Only pending payroll records can be rejected."
            );
            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Reject Payroll");

        alert.setHeaderText("Confirm Payroll Rejection");

        alert.setContentText(
                "Are you sure you want to reject payroll for " +
                        selectedPayroll.getEmployeeName() + "?"
        );

        if (alert.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {

            return;
        }

        String sql =
                "UPDATE HRM_SALARY SET STATUS = 'REJECTED' " +
                        "WHERE SALARY_ID = ? AND STATUS = 'PENDING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, selectedPayroll.getSalaryId());

            int result = ps.executeUpdate();

            if (result > 0) {

                selectedPayroll.setStatus("REJECTED");

                payrollTable.refresh();

                messageLabel.setText(
                        "Payroll rejected successfully."
                );

            } else {

                messageLabel.setText(
                        "Payroll was already processed or not found."
                );

                loadPayrollPR();
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Rejection Error: " + e.getMessage()
            );
        }
    }

    // Clear Payroll Details
    private void clearPayrollDetails() {

        selectedNameField.clear();
        selectedBaseSalaryField.clear();
        selectedOvertimeField.clear();
        selectedDeductionField.clear();
        selectedNetSalaryField.clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsPR() {

        monthField.clear();
        employeeIdField.clear();

        payrollTable.getSelectionModel().clearSelection();

        payrollList.clear();

        selectedPayroll = null;

        clearPayrollDetails();

        messageLabel.setText("All fields cleared.");
    }

    // Payroll Model Class
    public static class Payroll {

        private final int salaryId;

        private final String employeeId;
        private final String employeeName;

        private final BigDecimal baseSalary;
        private final BigDecimal overtimePayment;
        private final BigDecimal deduction;

        private BigDecimal netSalary;

        private String status;

        public Payroll(
                int salaryId,
                String employeeId,
                String employeeName,
                BigDecimal baseSalary,
                BigDecimal overtimePayment,
                BigDecimal deduction,
                BigDecimal netSalary,
                String status) {

            this.salaryId = salaryId;
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.baseSalary = baseSalary;
            this.overtimePayment = overtimePayment;
            this.deduction = deduction;
            this.netSalary = netSalary;
            this.status = status;
        }

        public int getSalaryId() {
            return salaryId;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public BigDecimal getBaseSalary() {
            return baseSalary;
        }

        public BigDecimal getOvertimePayment() {
            return overtimePayment;
        }

        public BigDecimal getDeduction() {
            return deduction;
        }

        public BigDecimal getNetSalary() {
            return netSalary;
        }

        public void setNetSalary(BigDecimal netSalary) {
            this.netSalary = netSalary;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
