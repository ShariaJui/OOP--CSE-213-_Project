
package com.example.simulating_operations_of_a_dairy_firm;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.text.Text;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class SubmitMonthlySalaryController {

    @FXML
    private TextField employeeIdField;

    @FXML
    private TextField employeeNameField;

    @FXML
    private DatePicker salaryMonthPicker;

    @FXML
    private TextField baseSalaryField;

    @FXML
    private TextField overtimeHoursField;

    @FXML
    private TextField overtimeRateField;

    @FXML
    private TextField deductionsField;

    @FXML
    private Text grossSalaryLabel;

    @FXML
    private Text netSalaryLabel;

    @FXML
    private Text approvalStatusLabel;

    @FXML
    private Text messageLabel;

    private double grossSalary;
    private double netSalary;

    // Initialize
    @FXML
    public void initialize() {

        salaryMonthPicker.setValue(
                java.time.LocalDate.now().withDayOfMonth(1)
        );

        grossSalaryLabel.setText("0.00");
        netSalaryLabel.setText("0.00");

        approvalStatusLabel.setText(
                "Pending Finance Approval"
        );

        messageLabel.setText(
                "Enter employee salary information."
        );
    }

    // Calculate Salary
    @FXML
    private void calculateSalaryOA(ActionEvent event) {

        try {

            double baseSalary =
                    Double.parseDouble(baseSalaryField.getText());

            double overtimeHours =
                    Double.parseDouble(overtimeHoursField.getText());

            double overtimeRate =
                    Double.parseDouble(overtimeRateField.getText());

            double deductions =
                    Double.parseDouble(deductionsField.getText());

            if (baseSalary < 0 || overtimeHours < 0 ||
                    overtimeRate < 0 || deductions < 0) {

                messageLabel.setText(
                        "Salary values cannot be negative!"
                );
                return;
            }

            if (deductions > baseSalary +
                    (overtimeHours * overtimeRate)) {

                messageLabel.setText(
                        "Deductions cannot exceed gross salary!"
                );
                return;
            }

            // Gross Salary Calculation
            grossSalary = baseSalary +
                    (overtimeHours * overtimeRate);

            // Net Salary Calculation
            netSalary = grossSalary - deductions;

            grossSalaryLabel.setText(
                    String.format("%.2f", grossSalary)
            );

            netSalaryLabel.setText(
                    String.format("%.2f", netSalary)
            );

            messageLabel.setText(
                    "Salary calculated successfully!"
            );

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter valid numeric salary values!"
            );
        }
    }

    // Submit Salary Record
    @FXML
    private void submitSalaryOA(ActionEvent event) {

        try {

            String employeeId =
                    employeeIdField.getText().trim();

            String employeeName =
                    employeeNameField.getText().trim();

            if (employeeId.isEmpty() ||
                    employeeName.isEmpty() ||
                    salaryMonthPicker.getValue() == null) {

                messageLabel.setText(
                        "Please complete all employee information!"
                );
                return;
            }

            // Validate salary fields and calculate again
            double baseSalary =
                    Double.parseDouble(baseSalaryField.getText());

            double overtimeHours =
                    Double.parseDouble(overtimeHoursField.getText());

            double overtimeRate =
                    Double.parseDouble(overtimeRateField.getText());

            double deductions =
                    Double.parseDouble(deductionsField.getText());

            if (baseSalary < 0 || overtimeHours < 0 ||
                    overtimeRate < 0 || deductions < 0) {

                messageLabel.setText(
                        "Salary values cannot be negative!"
                );
                return;
            }

            grossSalary = baseSalary +
                    (overtimeHours * overtimeRate);

            netSalary = grossSalary - deductions;

            if (deductions > grossSalary) {

                messageLabel.setText(
                        "Deductions cannot exceed gross salary!"
                );
                return;
            }

            // Format Salary Month
            YearMonth month = YearMonth.from(
                    salaryMonthPicker.getValue()
            );

            String salaryMonth = month.format(
                    DateTimeFormatter.ofPattern("MMMM yyyy")
            );

            String status = "Pending Finance Approval";

            // Display Submitted Record
            System.out.println("MONTHLY SALARY RECORD");
            System.out.println("--------------------------------");

            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Salary Month: " + salaryMonth);
            System.out.println("Base Salary: " + baseSalary);
            System.out.println("Overtime Hours: " + overtimeHours);
            System.out.println("Overtime Rate: " + overtimeRate);
            System.out.println("Gross Salary: " + grossSalary);
            System.out.println("Deductions: " + deductions);
            System.out.println("Net Salary: " + netSalary);
            System.out.println("Status: " + status);

            System.out.println("--------------------------------");

            // Update Approval Status
            approvalStatusLabel.setText(status);

            messageLabel.setText(
                    "Salary record submitted successfully!"
            );

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter valid numeric salary values!"
            );
        }
    }
}
