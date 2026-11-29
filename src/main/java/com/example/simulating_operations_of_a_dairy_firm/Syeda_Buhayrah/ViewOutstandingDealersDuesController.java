package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class ViewOutstandingDealersDuesController {

    @FXML
    private ComboBox<String> dealerIdComboBox;

    @FXML
    private ComboBox<String> statusFilterComboBox;

    @FXML
    private TextField totalUnpaidField;

    @FXML
    private TextField totalOverdueField;

    @FXML
    private TextField overdueCountField;

    @FXML
    private TableView<DealerDueRecord> duesTableView;

    @FXML
    private TableColumn<DealerDueRecord, String> invoiceIdColumn;

    @FXML
    private TableColumn<DealerDueRecord, String> dealerNameColumn;

    @FXML
    private TableColumn<DealerDueRecord, Integer> creditPeriodColumn;

    @FXML
    private TableColumn<DealerDueRecord, LocalDate> dueDateColumn;

    @FXML
    private TableColumn<DealerDueRecord, Double> unpaidAmountColumn;

    @FXML
    private TableColumn<DealerDueRecord, String> statusColumn;

    @FXML
    private Label messageLabel;

    private final ObservableList<DealerDueRecord> dueList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        LocalDate today = LocalDate.now();

        // Sample Dealer Outstanding Invoices
        dueList.addAll(

                new DealerDueRecord("INV-501", "DLR-01",
                        "Dhaka Fresh Mart", 15,
                        today.minusDays(5), 35000.00, "OVERDUE"),

                new DealerDueRecord("INV-502", "DLR-02",
                        "Uttara Dairy House", 30,
                        today.plusDays(10), 22000.00, "PENDING"),

                new DealerDueRecord("INV-503", "DLR-01",
                        "Dhaka Fresh Mart", 15,
                        today.plusDays(6), 18500.00, "PENDING"),

                new DealerDueRecord("INV-504", "DLR-03",
                        "Mirpur Super Store", 7,
                        today.minusDays(3), 41000.00, "OVERDUE"),

                new DealerDueRecord("INV-505", "DLR-04",
                        "Gulshan Agro Foods", 30,
                        today.minusDays(12), 60000.00, "OVERDUE")
        );

        // Dealer ID Filter Options
        dealerIdComboBox.setItems(
                FXCollections.observableArrayList(
                        "ALL",
                        "DLR-01",
                        "DLR-02",
                        "DLR-03",
                        "DLR-04"
                )
        );
        dealerIdComboBox.setValue("ALL");

        // Status Filter Options
        statusFilterComboBox.setItems(
                FXCollections.observableArrayList(
                        "ALL",
                        "OVERDUE",
                        "PENDING"
                )
        );
        statusFilterComboBox.setValue("ALL");

        // Bind Table Columns
        invoiceIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("invoiceId"));

        dealerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("dealerName"));

        creditPeriodColumn.setCellValueFactory(
                new PropertyValueFactory<>("creditPeriodDays"));

        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate"));

        unpaidAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("unpaidAmount"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        viewDuesOA();
    }

    // View Outstanding Dealers Dues
    @FXML
    private void viewDuesOA() {

        String selectedDealer = dealerIdComboBox.getValue();
        String selectedStatus = statusFilterComboBox.getValue();

        if (selectedDealer == null || selectedDealer.isEmpty()) {
            selectedDealer = "ALL";
        }

        if (selectedStatus == null || selectedStatus.isEmpty()) {
            selectedStatus = "ALL";
        }

        ObservableList<DealerDueRecord> filteredRecords =
                FXCollections.observableArrayList();

        double totalUnpaid = 0.0;
        double totalOverdue = 0.0;
        int overdueCount = 0;

        for (DealerDueRecord record : dueList) {

            boolean dealerMatch =
                    selectedDealer.equals("ALL")
                            || record.getDealerId().equalsIgnoreCase(selectedDealer);

            boolean statusMatch =
                    selectedStatus.equals("ALL")
                            || record.getStatus().equalsIgnoreCase(selectedStatus);

            if (dealerMatch && statusMatch) {

                filteredRecords.add(record);
                totalUnpaid += record.getUnpaidAmount();

                if (record.getStatus().equalsIgnoreCase("OVERDUE")) {
                    totalOverdue += record.getUnpaidAmount();
                    overdueCount++;
                }
            }
        }

        duesTableView.setItems(filteredRecords);

        totalUnpaidField.setText(
                String.format("%.2f", totalUnpaid));

        totalOverdueField.setText(
                String.format("%.2f", totalOverdue));

        overdueCountField.setText(
                String.valueOf(overdueCount));

        if (filteredRecords.isEmpty()) {

            messageLabel.setText(
                    "No outstanding dues found for the selected filter.");

        } else {

            messageLabel.setText(
                    "Loaded " + filteredRecords.size()
                            + " unpaid invoice(s) successfully.");
        }

        // Display Summary in Console
        System.out.println("===== OUTSTANDING DEALERS DUES =====");
        System.out.println("Dealer Filter: " + selectedDealer);
        System.out.println("Status Filter: " + selectedStatus);
        System.out.println("Total Unpaid Balance: " + totalUnpaid);
        System.out.println("Total Overdue Amount: " + totalOverdue);
        System.out.println("Overdue Invoices: " + overdueCount);
        System.out.println("====================================");
    }

    // Send Payment Follow-Up Reminder for Selected Row
    @FXML
    private void sendFollowUpOA() {

        DealerDueRecord selectedRecord =
                duesTableView.getSelectionModel().getSelectedItem();

        if (selectedRecord == null) {

            messageLabel.setText(
                    "Please select an invoice from the table to send a follow-up reminder.");
            return;
        }

        messageLabel.setText(
                "Payment follow-up reminder sent to "
                        + selectedRecord.getDealerName()
                        + " for Invoice " + selectedRecord.getInvoiceId()
                        + " (" + String.format("%.2f", selectedRecord.getUnpaidAmount()) + " BDT)!");

        System.out.println("===== PAYMENT FOLLOW-UP SENT =====");
        System.out.println("Invoice ID: " + selectedRecord.getInvoiceId());
        System.out.println("Dealer: " + selectedRecord.getDealerName()
                + " (" + selectedRecord.getDealerId() + ")");
        System.out.println("Credit Period: " + selectedRecord.getCreditPeriodDays() + " days");
        System.out.println("Due Date: " + selectedRecord.getDueDate());
        System.out.println("Unpaid Amount: " + selectedRecord.getUnpaidAmount() + " BDT");
        System.out.println("Status: " + selectedRecord.getStatus());
        System.out.println("==================================");
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOA() {

        dealerIdComboBox.setValue("ALL");
        statusFilterComboBox.setValue("ALL");

        totalUnpaidField.clear();
        totalOverdueField.clear();
        overdueCountField.clear();

        duesTableView.getItems().clear();
        messageLabel.setText("");
    }

    // Dealer Due Record Model Class
    public static class DealerDueRecord {

        private final String invoiceId;
        private final String dealerId;
        private final String dealerName;
        private final int creditPeriodDays;
        private final LocalDate dueDate;
        private final double unpaidAmount;
        private final String status;

        public DealerDueRecord(String invoiceId,
                               String dealerId,
                               String dealerName,
                               int creditPeriodDays,
                               LocalDate dueDate,
                               double unpaidAmount,
                               String status) {

            this.invoiceId = invoiceId;
            this.dealerId = dealerId;
            this.dealerName = dealerName;
            this.creditPeriodDays = creditPeriodDays;
            this.dueDate = dueDate;
            this.unpaidAmount = unpaidAmount;
            this.status = status;
        }

        public String getInvoiceId() {
            return invoiceId;
        }

        public String getDealerId() {
            return dealerId;
        }

        public String getDealerName() {
            return dealerName;
        }

        public int getCreditPeriodDays() {
            return creditPeriodDays;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public double getUnpaidAmount() {
            return unpaidAmount;
        }

        public String getStatus() {
            return status;
        }
    }
}