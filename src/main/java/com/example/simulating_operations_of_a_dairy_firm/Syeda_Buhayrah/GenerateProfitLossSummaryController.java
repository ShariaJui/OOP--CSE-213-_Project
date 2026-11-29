package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class GenerateProfitLossSummaryController {

    @FXML
    private DatePicker fromDatePicker;

    @FXML
    private DatePicker toDatePicker;

    @FXML
    private TextField totalRevenueField;

    @FXML
    private TextField rawMaterialExpenseField;

    @FXML
    private TextField payrollExpenseField;

    @FXML
    private TextField operationalExpenseField;

    @FXML
    private TextField totalExpensesField;

    @FXML
    private TextField netProfitLossField;

    @FXML
    private TextField statusField;

    @FXML
    private Label messageLabel;

    private final ObservableList<FinancialEntry> financialEntries =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        LocalDate today = LocalDate.now();

        // Sample Financial Entries across Sales, Raw Material, Payroll, and Operational Costs
        financialEntries.addAll(

                new FinancialEntry(today.minusDays(5), "SALES",
                        "Wholesale Milk & Dairy Sales", 85000.00),

                new FinancialEntry(today.minusDays(4), "RAW_MATERIAL",
                        "Raw Milk Collection from Farmers", 32000.00),

                new FinancialEntry(today.minusDays(3), "PAYROLL",
                        "Plant & Distribution Staff Salaries", 18000.00),

                new FinancialEntry(today.minusDays(2), "OPERATIONAL",
                        "Cold Storage Electricity & Packaging", 9500.00),

                new FinancialEntry(today.minusDays(1), "SALES",
                        "Retail & Dealer Order Revenue", 42000.00),

                new FinancialEntry(today, "RAW_MATERIAL",
                        "Morning Milk Collection Batch", 14500.00),

                new FinancialEntry(today, "OPERATIONAL",
                        "Delivery Fleet Fuel & Maintenance", 4000.00)
        );

        fromDatePicker.setValue(today.minusDays(7));
        toDatePicker.setValue(today);

        clearSummaryDetails();
    }

    // Validate Date Range
    private boolean validateDateRange() {

        LocalDate fromDate = fromDatePicker.getValue();
        LocalDate toDate = toDatePicker.getValue();

        if (fromDate == null || toDate == null) {

            messageLabel.setText(
                    "Please select both From Date and To Date.");
            return false;
        }

        if (fromDate.isAfter(toDate)) {

            messageLabel.setText(
                    "From Date cannot be later than To Date.");
            return false;
        }

        return true;
    }

    // Generate Profit / Loss Summary
    @FXML
    private void generateSummaryOA() {

        if (!validateDateRange()) {
            return;
        }

        LocalDate fromDate = fromDatePicker.getValue();
        LocalDate toDate = toDatePicker.getValue();

        double totalRevenue = 0.0;
        double rawMaterialExpense = 0.0;
        double payrollExpense = 0.0;
        double operationalExpense = 0.0;
        int matchedCount = 0;

        for (FinancialEntry entry : financialEntries) {

            LocalDate entryDate = entry.getDate();

            boolean withinRange =
                    !entryDate.isBefore(fromDate)
                            && !entryDate.isAfter(toDate);

            if (withinRange) {

                matchedCount++;

                switch (entry.getCategory()) {

                    case "SALES":
                        totalRevenue += entry.getAmount();
                        break;

                    case "RAW_MATERIAL":
                        rawMaterialExpense += entry.getAmount();
                        break;

                    case "PAYROLL":
                        payrollExpense += entry.getAmount();
                        break;

                    case "OPERATIONAL":
                        operationalExpense += entry.getAmount();
                        break;
                }
            }
        }

        if (matchedCount == 0) {

            clearSummaryDetails();
            messageLabel.setText(
                    "No financial records found between "
                            + fromDate + " and " + toDate + ".");
            return;
        }

        double totalExpenses =
                rawMaterialExpense + payrollExpense + operationalExpense;

        double netProfitLoss =
                totalRevenue - totalExpenses;

        String financialStatus;

        if (netProfitLoss > 0) {
            financialStatus = "NET PROFIT";
        } else if (netProfitLoss < 0) {
            financialStatus = "NET LOSS";
        } else {
            financialStatus = "BREAK-EVEN";
        }

        // Display Results
        totalRevenueField.setText(
                String.format("%.2f", totalRevenue));

        rawMaterialExpenseField.setText(
                String.format("%.2f", rawMaterialExpense));

        payrollExpenseField.setText(
                String.format("%.2f", payrollExpense));

        operationalExpenseField.setText(
                String.format("%.2f", operationalExpense));

        totalExpensesField.setText(
                String.format("%.2f", totalExpenses));

        netProfitLossField.setText(
                String.format("%.2f", netProfitLoss));

        statusField.setText(financialStatus);

        messageLabel.setText(
                "Profit/Loss summary generated successfully ("
                        + matchedCount + " records processed)!");

        // Display Summary in Console
        System.out.println("===== PROFIT / LOSS SUMMARY =====");

        System.out.println("Date Range: " + fromDate + " to " + toDate);

        System.out.println("Total Sales Revenue: " + totalRevenue);

        System.out.println("Raw Material Expenses: " + rawMaterialExpense);

        System.out.println("Payroll Expenses: " + payrollExpense);

        System.out.println("Operational Expenses: " + operationalExpense);

        System.out.println("Total Expenses: " + totalExpenses);

        System.out.println("Net Profit / Loss: " + netProfitLoss);

        System.out.println("Financial Status: " + financialStatus);

        System.out.println("=================================");
    }

    // Clear Summary Fields
    private void clearSummaryDetails() {

        totalRevenueField.clear();
        rawMaterialExpenseField.clear();
        payrollExpenseField.clear();
        operationalExpenseField.clear();
        totalExpensesField.clear();
        netProfitLossField.clear();
        statusField.clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOA() {

        fromDatePicker.setValue(null);
        toDatePicker.setValue(null);

        clearSummaryDetails();

        messageLabel.setText("");
    }

    // Financial Entry Model Class
    public static class FinancialEntry {

        private final LocalDate date;
        private final String category;
        private final String description;
        private final double amount;

        public FinancialEntry(LocalDate date,
                              String category,
                              String description,
                              double amount) {

            this.date = date;
            this.category = category;
            this.description = description;
            this.amount = amount;
        }

        public LocalDate getDate() {
            return date;
        }

        public String getCategory() {
            return category;
        }

        public String getDescription() {
            return description;
        }

        public double getAmount() {
            return amount;
        }
    }
}