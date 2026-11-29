package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class ViewDailyCashFlowController {

    @FXML
    private DatePicker cashFlowDatePicker;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private TextField openingBalanceField;

    @FXML
    private TextField totalIncomeField;

    @FXML
    private TextField totalExpenseField;

    @FXML
    private TextField availableBalanceField;

    @FXML
    private TableView<CashFlowRecord> cashFlowTableView;

    @FXML
    private TableColumn<CashFlowRecord, String> transactionIdColumn;

    @FXML
    private TableColumn<CashFlowRecord, String> categoryColumn;

    @FXML
    private TableColumn<CashFlowRecord, String> descriptionColumn;

    @FXML
    private TableColumn<CashFlowRecord, String> typeColumn;

    @FXML
    private TableColumn<CashFlowRecord, Double> amountColumn;

    @FXML
    private Label messageLabel;

    private final ObservableList<CashFlowRecord> cashFlowList =
            FXCollections.observableArrayList();

    private final double openingBalance = 50000.00;

    @FXML
    public void initialize() {

        LocalDate today = LocalDate.now();

        // Sample Daily Cash Flow Records
        cashFlowList.addAll(

                new CashFlowRecord("TXN-101", today,
                        "Milk Collection",
                        "Morning Farmer Milk Payout",
                        "EXPENSE", 18500.00),

                new CashFlowRecord("TXN-102", today,
                        "Milk Sales",
                        "Dealer Bulk Cash Collection",
                        "INCOME", 45000.00),

                new CashFlowRecord("TXN-103", today,
                        "Payroll",
                        "Daily Plant Staff Wages",
                        "EXPENSE", 6500.00),

                new CashFlowRecord("TXN-104", today,
                        "Operational Costs",
                        "Chilling Plant Fuel & Maintenance",
                        "EXPENSE", 3200.00),

                new CashFlowRecord("TXN-105", today,
                        "Milk Sales",
                        "Direct Outlet Cash Sales",
                        "INCOME", 12000.00)
        );

        // Category Filter Options
        categoryComboBox.setItems(
                FXCollections.observableArrayList(
                        "ALL",
                        "Milk Collection",
                        "Milk Sales",
                        "Payroll",
                        "Operational Costs"
                )
        );

        categoryComboBox.setValue("ALL");
        cashFlowDatePicker.setValue(today);

        // Bind Table Columns
        transactionIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionId"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        viewCashFlowOA();
    }

    // Validate Filter Selection
    private boolean validateFilters() {

        if (cashFlowDatePicker.getValue() == null) {

            messageLabel.setText(
                    "Please select a date to view cash flow.");
            return false;
        }

        return true;
    }

    // View Daily Cash Flow
    @FXML
    private void viewCashFlowOA() {

        if (!validateFilters()) {
            return;
        }

        LocalDate selectedDate = cashFlowDatePicker.getValue();
        String selectedCategory = categoryComboBox.getValue();

        if (selectedCategory == null || selectedCategory.isEmpty()) {
            selectedCategory = "ALL";
        }

        ObservableList<CashFlowRecord> filteredRecords =
                FXCollections.observableArrayList();

        double totalIncome = 0.0;
        double totalExpense = 0.0;

        for (CashFlowRecord record : cashFlowList) {

            boolean dateMatch =
                    record.getDate().equals(selectedDate);

            boolean categoryMatch =
                    selectedCategory.equals("ALL")
                            || record.getCategory().equalsIgnoreCase(selectedCategory);

            if (dateMatch && categoryMatch) {

                filteredRecords.add(record);

                if (record.getType().equalsIgnoreCase("INCOME")) {

                    totalIncome += record.getAmount();

                } else if (record.getType().equalsIgnoreCase("EXPENSE")) {

                    totalExpense += record.getAmount();
                }
            }
        }

        cashFlowTableView.setItems(filteredRecords);

        double availableBalance =
                openingBalance + totalIncome - totalExpense;

        openingBalanceField.setText(
                String.format("%.2f", openingBalance));

        totalIncomeField.setText(
                String.format("%.2f", totalIncome));

        totalExpenseField.setText(
                String.format("%.2f", totalExpense));

        availableBalanceField.setText(
                String.format("%.2f", availableBalance));

        if (filteredRecords.isEmpty()) {

            messageLabel.setText(
                    "No cash flow records found for " + selectedDate + ".");

        } else {

            messageLabel.setText(
                    "Daily cash flow loaded successfully for "
                            + selectedDate + "!");
        }

        // Display Cash Flow Summary in Console
        System.out.println("===== DAILY CASH FLOW SUMMARY =====");

        System.out.println("Date: " + selectedDate);

        System.out.println("Category: " + selectedCategory);

        System.out.println("Opening Balance: " + openingBalance);

        System.out.println("Total Cash Income: " + totalIncome);

        System.out.println("Total Cash Expense: " + totalExpense);

        System.out.println("Available Balance: " + availableBalance);

        System.out.println("===================================");
    }

    // Clear Summary Details
    private void clearSummaryDetails() {

        openingBalanceField.clear();
        totalIncomeField.clear();
        totalExpenseField.clear();
        availableBalanceField.clear();
        cashFlowTableView.getItems().clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOA() {

        cashFlowDatePicker.setValue(null);
        categoryComboBox.setValue("ALL");

        clearSummaryDetails();

        messageLabel.setText("");
    }

    // Cash Flow Record Model Class
    public static class CashFlowRecord {

        private final String transactionId;
        private final LocalDate date;
        private final String category;
        private final String description;
        private final String type;
        private final double amount;

        public CashFlowRecord(String transactionId,
                              LocalDate date,
                              String category,
                              String description,
                              String type,
                              double amount) {

            this.transactionId = transactionId;
            this.date = date;
            this.category = category;
            this.description = description;
            this.type = type;
            this.amount = amount;
        }

        public String getTransactionId() {
            return transactionId;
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

        public String getType() {
            return type;
        }

        public double getAmount() {
            return amount;
        }
    }
}