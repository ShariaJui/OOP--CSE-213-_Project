
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GenerateHRAttendanceReportController {

    @FXML
    private ComboBox<String> reportTypeComboBox;

    @FXML
    private ComboBox<String> departmentComboBox;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TableView<ReportRow> reportTable;

    @FXML
    private TableColumn<ReportRow, String> employeeIdColumn;

    @FXML
    private TableColumn<ReportRow, String> employeeNameColumn;

    @FXML
    private TableColumn<ReportRow, String> departmentColumn;

    @FXML
    private TableColumn<ReportRow, Integer> presentDaysColumn;

    @FXML
    private TableColumn<ReportRow, Integer> absentDaysColumn;

    @FXML
    private TableColumn<ReportRow, BigDecimal> baseSalaryColumn;

    @FXML
    private TableColumn<ReportRow, BigDecimal> overtimePaymentColumn;

    @FXML
    private TableColumn<ReportRow, BigDecimal> netSalaryColumn;

    @FXML
    private Label messageLabel;

    private final ObservableList<ReportRow> reportList =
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

        reportTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Attendance Report",
                        "Payroll Summary"
                )
        );

        departmentComboBox.setItems(
                FXCollections.observableArrayList(
                        "All Departments",
                        "Production",
                        "Quality Control",
                        "Sales",
                        "Accounts",
                        "Human Resources",
                        "Distribution"
                )
        );

        departmentComboBox.setValue("All Departments");

        // Connect Table Columns With Model Class
        employeeIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("employeeId")
        );

        employeeNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("employeeName")
        );

        departmentColumn.setCellValueFactory(
                new PropertyValueFactory<>("department")
        );

        presentDaysColumn.setCellValueFactory(
                new PropertyValueFactory<>("presentDays")
        );

        absentDaysColumn.setCellValueFactory(
                new PropertyValueFactory<>("absentDays")
        );

        baseSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("baseSalary")
        );

        overtimePaymentColumn.setCellValueFactory(
                new PropertyValueFactory<>("overtimePayment")
        );

        netSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("netSalary")
        );

        reportTable.setItems(reportList);
    }

    // Validate Report Criteria
    private boolean validateFields() {

        if (reportTypeComboBox.getValue() == null) {

            messageLabel.setText(
                    "Please select report type."
            );
            return false;
        }

        if (departmentComboBox.getValue() == null) {

            messageLabel.setText(
                    "Please select department."
            );
            return false;
        }

        if (startDatePicker.getValue() == null ||
                endDatePicker.getValue() == null) {

            messageLabel.setText(
                    "Please select start date and end date."
            );
            return false;
        }

        if (startDatePicker.getValue().isAfter(
                endDatePicker.getValue())) {

            messageLabel.setText(
                    "Start date cannot be after end date."
            );
            return false;
        }

        return true;
    }

    // Generate Report
    @FXML
    private void generateReportHR() {

        if (!validateFields()) {
            return;
        }

        reportList.clear();

        String reportType = reportTypeComboBox.getValue();

        if (reportType.equals("Attendance Report")) {

            generateAttendanceReport();

        } else if (reportType.equals("Payroll Summary")) {

            generatePayrollReport();
        }
    }

    // Generate Attendance Report
    private void generateAttendanceReport() {

        String sql =
                "SELECT e.EMPLOYEE_ID, " +
                        "e.EMPLOYEE_NAME, " +
                        "e.DEPARTMENT, " +

                        "SUM(CASE WHEN UPPER(a.STATUS) = 'PRESENT' " +
                        "THEN 1 ELSE 0 END) AS PRESENT_DAYS, " +

                        "SUM(CASE WHEN UPPER(a.STATUS) = 'ABSENT' " +
                        "THEN 1 ELSE 0 END) AS ABSENT_DAYS " +

                        "FROM HRM_EMPLOYEE e " +

                        "LEFT JOIN HRM_ATTENDANCE a " +
                        "ON e.EMPLOYEE_ID = a.EMPLOYEE_ID " +

                        "AND a.ATTENDANCE_DATE BETWEEN ? AND ? " +

                        "WHERE (? = 'All Departments' " +
                        "OR e.DEPARTMENT = ?) " +

                        "GROUP BY e.EMPLOYEE_ID, " +
                        "e.EMPLOYEE_NAME, e.DEPARTMENT";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(
                    startDatePicker.getValue()));

            ps.setDate(2, java.sql.Date.valueOf(
                    endDatePicker.getValue()));

            ps.setString(3, departmentComboBox.getValue());

            ps.setString(4, departmentComboBox.getValue());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ReportRow row = new ReportRow(

                            rs.getString("EMPLOYEE_ID"),

                            rs.getString("EMPLOYEE_NAME"),

                            rs.getString("DEPARTMENT"),

                            rs.getInt("PRESENT_DAYS"),

                            rs.getInt("ABSENT_DAYS"),

                            BigDecimal.ZERO,

                            BigDecimal.ZERO,

                            BigDecimal.ZERO
                    );

                    reportList.add(row);
                }
            }

            messageLabel.setText(
                    reportList.size() +
                            " attendance records generated successfully."
            );

        } catch (SQLException e) {

            messageLabel.setText(
                    "Attendance Report Error: " + e.getMessage()
            );
        }
    }

    // Generate Payroll Summary
    private void generatePayrollReport() {

        String sql =
                "SELECT e.EMPLOYEE_ID, " +
                        "e.EMPLOYEE_NAME, " +
                        "e.DEPARTMENT, " +

                        "SUM(s.BASE_SALARY) AS BASE_SALARY, " +

                        "SUM(s.OVERTIME_PAYMENT) AS OVERTIME_PAYMENT, " +

                        "SUM(s.NET_SALARY) AS NET_SALARY " +

                        "FROM HRM_EMPLOYEE e " +

                        "INNER JOIN HRM_SALARY s " +
                        "ON e.EMPLOYEE_ID = s.EMPLOYEE_ID " +

                        "WHERE s.SALARY_MONTH BETWEEN ? AND ? " +

                        "AND (? = 'All Departments' " +
                        "OR e.DEPARTMENT = ?) " +

                        "GROUP BY e.EMPLOYEE_ID, " +
                        "e.EMPLOYEE_NAME, e.DEPARTMENT";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(
                    startDatePicker.getValue()));

            ps.setDate(2, java.sql.Date.valueOf(
                    endDatePicker.getValue()));

            ps.setString(3, departmentComboBox.getValue());

            ps.setString(4, departmentComboBox.getValue());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ReportRow row = new ReportRow(

                            rs.getString("EMPLOYEE_ID"),

                            rs.getString("EMPLOYEE_NAME"),

                            rs.getString("DEPARTMENT"),

                            0,

                            0,

                            getDecimal(rs, "BASE_SALARY"),

                            getDecimal(rs, "OVERTIME_PAYMENT"),

                            getDecimal(rs, "NET_SALARY")
                    );

                    reportList.add(row);
                }
            }

            messageLabel.setText(
                    reportList.size() +
                            " payroll records generated successfully."
            );

        } catch (SQLException e) {

            messageLabel.setText(
                    "Payroll Report Error: " + e.getMessage()
            );
        }
    }

    // Safely Read Decimal Values
    private BigDecimal getDecimal(
            ResultSet rs, String columnName) throws SQLException {

        BigDecimal value = rs.getBigDecimal(columnName);

        return value == null ? BigDecimal.ZERO : value;
    }

    // Export Report To CSV
    @FXML
    private void exportReportHR() {

        if (reportList.isEmpty()) {

            messageLabel.setText(
                    "Please generate a report before exporting."
            );
            return;
        }

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Save HR Report");

        fileChooser.setInitialFileName("HR_Report.csv");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "CSV Files", "*.csv"
                )
        );

        File file = fileChooser.showSaveDialog(
                reportTable.getScene().getWindow()
        );

        if (file == null) {
            return;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                file.toPath(), StandardCharsets.UTF_8)) {

            writer.write(
                    "Employee ID,Employee Name,Department," +
                            "Present Days,Absent Days,Base Salary," +
                            "Overtime Payment,Net Salary"
            );

            writer.newLine();

            for (ReportRow row : reportList) {

                writer.write(
                        csv(row.getEmployeeId()) + "," +
                                csv(row.getEmployeeName()) + "," +
                                csv(row.getDepartment()) + "," +
                                row.getPresentDays() + "," +
                                row.getAbsentDays() + "," +
                                row.getBaseSalary() + "," +
                                row.getOvertimePayment() + "," +
                                row.getNetSalary()
                );

                writer.newLine();
            }

            messageLabel.setText(
                    "Report exported successfully: " +
                            file.getAbsolutePath()
            );

        } catch (IOException e) {

            messageLabel.setText(
                    "Export Error: " + e.getMessage()
            );
        }
    }

    // CSV Text Formatting
    private String csv(String value) {

        if (value == null) {
            return "\"\"";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // Clear All Fields
    @FXML
    private void clearFieldsHR() {

        reportTypeComboBox.setValue(null);

        departmentComboBox.setValue("All Departments");

        startDatePicker.setValue(null);

        endDatePicker.setValue(null);

        reportList.clear();

        messageLabel.setText("All fields cleared.");
    }

    // Report Model Class
    public static class ReportRow {

        private final String employeeId;
        private final String employeeName;
        private final String department;

        private final Integer presentDays;
        private final Integer absentDays;

        private final BigDecimal baseSalary;
        private final BigDecimal overtimePayment;
        private final BigDecimal netSalary;

        public ReportRow(
                String employeeId,
                String employeeName,
                String department,
                Integer presentDays,
                Integer absentDays,
                BigDecimal baseSalary,
                BigDecimal overtimePayment,
                BigDecimal netSalary) {

            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.department = department;
            this.presentDays = presentDays;
            this.absentDays = absentDays;
            this.baseSalary = baseSalary;
            this.overtimePayment = overtimePayment;
            this.netSalary = netSalary;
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

        public Integer getPresentDays() {
            return presentDays;
        }

        public Integer getAbsentDays() {
            return absentDays;
        }

        public BigDecimal getBaseSalary() {
            return baseSalary;
        }

        public BigDecimal getOvertimePayment() {
            return overtimePayment;
        }

        public BigDecimal getNetSalary() {
            return netSalary;
        }
    }
}
