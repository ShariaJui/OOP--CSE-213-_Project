package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ApproveVendorInvoiceController {

    @FXML
    private ComboBox<String> invoiceIdComboBox;

    @FXML
    private TextField vendorNameField;

    @FXML
    private TextField categoryField;

    @FXML
    private TextField poIdField;

    @FXML
    private TextField poAmountField;

    @FXML
    private TextField billAmountField;

    @FXML
    private TextField varianceField;

    @FXML
    private TextField statusField;

    @FXML
    private Label messageLabel;

    private VendorInvoice selectedInvoice;

    private final ObservableList<VendorInvoice> invoiceList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Sample Submitted Supplier Bills against Purchase Orders
        invoiceList.addAll(

                new VendorInvoice("VINV-201", "Bengal Packaging Ltd.",
                        "Packaging", "PO-8801",
                        45000.00, 45000.00, "PENDING"),

                new VendorInvoice("VINV-202", "Chilling Tech Engineering",
                        "Equipment", "PO-8804",
                        120000.00, 120000.00, "PENDING"),

                new VendorInvoice("VINV-203", "Dhaka Industrial Services",
                        "Maintenance", "PO-8809",
                        18500.00, 21000.00, "PENDING"),

                new VendorInvoice("VINV-204", "Apex Tetra Foil Co.",
                        "Packaging", "PO-8812",
                        62000.00, 62000.00, "PENDING")
        );

        ObservableList<String> invoiceIds =
                FXCollections.observableArrayList();

        for (VendorInvoice invoice : invoiceList) {
            invoiceIds.add(invoice.getInvoiceId());
        }

        invoiceIdComboBox.setItems(invoiceIds);

        clearInvoiceDetails();
    }

    // Load Vendor Invoice & Compare Against Purchase Order
    @FXML
    private void loadInvoiceOA() {

        String invoiceId = invoiceIdComboBox.getValue();

        if (invoiceId == null || invoiceId.isEmpty()) {

            messageLabel.setText(
                    "Please select a Vendor Invoice ID.");
            return;
        }

        selectedInvoice = null;

        for (VendorInvoice invoice : invoiceList) {

            if (invoice.getInvoiceId().equals(invoiceId)) {

                selectedInvoice = invoice;
                break;
            }
        }

        if (selectedInvoice == null) {

            clearInvoiceDetails();
            messageLabel.setText("Vendor invoice not found.");
            return;
        }

        double variance = selectedInvoice.getBillAmount()
                - selectedInvoice.getPoAmount();

        vendorNameField.setText(selectedInvoice.getVendorName());
        categoryField.setText(selectedInvoice.getCategory());
        poIdField.setText(selectedInvoice.getPoId());
        poAmountField.setText(
                String.format("%.2f", selectedInvoice.getPoAmount()));
        billAmountField.setText(
                String.format("%.2f", selectedInvoice.getBillAmount()));
        varianceField.setText(
                String.format("%.2f", variance));
        statusField.setText(selectedInvoice.getStatus());

        if (variance > 0) {

            messageLabel.setText(
                    "Warning: Submitted bill exceeds Purchase Order ("
                            + selectedInvoice.getPoId() + ") by "
                            + String.format("%.2f", variance) + " BDT.");

        } else {

            messageLabel.setText(
                    "Invoice matched against Purchase Order "
                            + selectedInvoice.getPoId() + " successfully.");
        }
    }

    // Validate Selection Before Approval / Rejection
    private boolean validateInvoiceSelection() {

        if (selectedInvoice == null) {

            messageLabel.setText(
                    "Please load a vendor invoice first.");
            return false;
        }

        if (!selectedInvoice.getStatus().equals("PENDING")) {

            messageLabel.setText(
                    "This invoice has already been processed ("
                            + selectedInvoice.getStatus() + ").");
            return false;
        }

        return true;
    }

    // Approve Vendor Invoice for Payment Release
    @FXML
    private void approveInvoiceOA() {

        if (!validateInvoiceSelection()) {
            return;
        }

        if (selectedInvoice.getBillAmount()
                > selectedInvoice.getPoAmount()) {

            messageLabel.setText(
                    "Cannot approve: Submitted bill amount exceeds Purchase Order limit!");
            return;
        }

        selectedInvoice.setStatus("APPROVED FOR PAYMENT");
        statusField.setText(selectedInvoice.getStatus());

        messageLabel.setText(
                "Vendor Invoice " + selectedInvoice.getInvoiceId()
                        + " (" + selectedInvoice.getVendorName()
                        + ") approved for payment release!");

        // Display Approval Summary in Console
        System.out.println("===== VENDOR INVOICE APPROVED =====");
        System.out.println("Invoice ID: " + selectedInvoice.getInvoiceId());
        System.out.println("Vendor Name: " + selectedInvoice.getVendorName());
        System.out.println("Category: " + selectedInvoice.getCategory());
        System.out.println("Purchase Order ID: " + selectedInvoice.getPoId());
        System.out.println("PO Amount (BDT): " + selectedInvoice.getPoAmount());
        System.out.println("Bill Amount (BDT): " + selectedInvoice.getBillAmount());
        System.out.println("Status: " + selectedInvoice.getStatus());
        System.out.println("===================================");
    }

    // Reject Discrepant Vendor Invoice
    @FXML
    private void rejectInvoiceOA() {

        if (!validateInvoiceSelection()) {
            return;
        }

        selectedInvoice.setStatus("REJECTED");
        statusField.setText(selectedInvoice.getStatus());

        messageLabel.setText(
                "Vendor Invoice " + selectedInvoice.getInvoiceId()
                        + " has been rejected due to PO discrepancy.");

        // Display Rejection Summary in Console
        System.out.println("===== VENDOR INVOICE REJECTED =====");
        System.out.println("Invoice ID: " + selectedInvoice.getInvoiceId());
        System.out.println("Vendor Name: " + selectedInvoice.getVendorName());
        System.out.println("Purchase Order ID: " + selectedInvoice.getPoId());
        System.out.println("Status: " + selectedInvoice.getStatus());
        System.out.println("===================================");
    }

    // Clear Invoice Details
    private void clearInvoiceDetails() {

        vendorNameField.clear();
        categoryField.clear();
        poIdField.clear();
        poAmountField.clear();
        billAmountField.clear();
        varianceField.clear();
        statusField.clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOA() {

        invoiceIdComboBox.setValue(null);
        selectedInvoice = null;
        clearInvoiceDetails();
        messageLabel.setText("");
    }

    // Vendor Invoice Model Class
    public static class VendorInvoice {

        private final String invoiceId;
        private final String vendorName;
        private final String category;
        private final String poId;
        private final double poAmount;
        private final double billAmount;
        private String status;

        public VendorInvoice(String invoiceId,
                             String vendorName,
                             String category,
                             String poId,
                             double poAmount,
                             double billAmount,
                             String status) {

            this.invoiceId = invoiceId;
            this.vendorName = vendorName;
            this.category = category;
            this.poId = poId;
            this.poAmount = poAmount;
            this.billAmount = billAmount;
            this.status = status;
        }

        public String getInvoiceId() {
            return invoiceId;
        }

        public String getVendorName() {
            return vendorName;
        }

        public String getCategory() {
            return category;
        }

        public String getPoId() {
            return poId;
        }

        public double getPoAmount() {
            return poAmount;
        }

        public double getBillAmount() {
            return billAmount;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}