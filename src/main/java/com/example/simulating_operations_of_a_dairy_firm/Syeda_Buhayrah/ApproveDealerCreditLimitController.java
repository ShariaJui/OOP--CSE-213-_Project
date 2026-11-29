package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ApproveDealerCreditLimitController {

    @FXML
    private ComboBox<String> dealerIdComboBox;

    @FXML
    private TextField dealerNameField;

    @FXML
    private TextField currentCreditLimitField;

    @FXML
    private TextField newCreditLimitField;

    @FXML
    private Label messageLabel;

    private Dealer selectedDealer;

    private final ObservableList<Dealer> dealerList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Sample dealer records
        dealerList.addAll(
                new Dealer("DLR-101", "Rahim Traders", 50000),
                new Dealer("DLR-102", "Karim Dairy Store", 75000),
                new Dealer("DLR-103", "Nusrat Enterprise", 100000),
                new Dealer("DLR-104", "Sadia Distributors", 60000),
                new Dealer("DLR-105", "Tanvir Milk Center", 85000)
        );

        // Load dealer IDs into ComboBox
        ObservableList<String> dealerIds =
                FXCollections.observableArrayList();

        for (Dealer dealer : dealerList) {
            dealerIds.add(dealer.getDealerId());
        }

        dealerIdComboBox.setItems(dealerIds);
    }

    // Load selected dealer details
    @FXML
    private void loadDealerOA() {

        String dealerId = dealerIdComboBox.getValue();

        if (dealerId == null) {
            messageLabel.setText("Please select a Dealer ID.");
            return;
        }

        selectedDealer = null;

        for (Dealer dealer : dealerList) {

            if (dealer.getDealerId().equals(dealerId)) {
                selectedDealer = dealer;
                break;
            }
        }

        if (selectedDealer != null) {

            dealerNameField.setText(selectedDealer.getDealerName());

            currentCreditLimitField.setText(
                    String.format("%.2f",
                            selectedDealer.getCreditLimit())
            );

            newCreditLimitField.clear();

            messageLabel.setText(
                    "Dealer information loaded successfully."
            );
        }
    }

    // Approve and update dealer credit limit
    @FXML
    private void approveCreditLimitOA() {

        if (selectedDealer == null) {
            messageLabel.setText(
                    "Please load dealer information first."
            );
            return;
        }

        String amountText = newCreditLimitField.getText().trim();

        if (amountText.isEmpty()) {
            messageLabel.setText(
                    "Please enter the new credit limit."
            );
            return;
        }

        double newLimit;

        try {
            newLimit = Double.parseDouble(amountText);

            if (!Double.isFinite(newLimit) || newLimit <= 0) {
                messageLabel.setText(
                        "Credit limit must be a positive amount."
                );
                return;
            }

        } catch (NumberFormatException e) {
            messageLabel.setText(
                    "Please enter a valid numeric amount."
            );
            return;
        }

        // Update dealer credit limit
        selectedDealer.setCreditLimit(newLimit);

        currentCreditLimitField.setText(
                String.format("%.2f", newLimit)
        );

        // Display approval details
        System.out.println("===== DEALER CREDIT APPROVAL =====");
        System.out.println("Dealer ID: " + selectedDealer.getDealerId());
        System.out.println("Dealer Name: " + selectedDealer.getDealerName());
        System.out.println("Approved Credit Limit: BDT " + newLimit);
        System.out.println("Approval Status: Approved");
        System.out.println("=================================");

        messageLabel.setText(
                "Credit limit approved successfully for "
                        + selectedDealer.getDealerName() + "!"
        );

        newCreditLimitField.clear();
    }

    // Clear form fields
    @FXML
    private void clearFieldsOA() {

        dealerIdComboBox.setValue(null);
        dealerNameField.clear();
        currentCreditLimitField.clear();
        newCreditLimitField.clear();

        selectedDealer = null;

        messageLabel.setText("");
    }

    // Dealer model class
    public static class Dealer {

        private final String dealerId;
        private final String dealerName;
        private double creditLimit;

        public Dealer(String dealerId, String dealerName,
                      double creditLimit) {

            this.dealerId = dealerId;
            this.dealerName = dealerName;
            this.creditLimit = creditLimit;
        }

        public String getDealerId() {
            return dealerId;
        }

        public String getDealerName() {
            return dealerName;
        }

        public double getCreditLimit() {
            return creditLimit;
        }

        public void setCreditLimit(double creditLimit) {
            this.creditLimit = creditLimit;
        }
    }
}
