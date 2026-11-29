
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
import java.time.LocalDate;

public class LogRawMaterialExpenseController {

    @FXML
    private TextField centerIdField;

    @FXML
    private DatePicker collectionDatePicker;

    @FXML
    private TableView<CollectionRecord> collectionTable;

    @FXML
    private TableColumn<CollectionRecord, Integer> recordIdColumn;

    @FXML
    private TableColumn<CollectionRecord, String> centerColumn;

    @FXML
    private TableColumn<CollectionRecord, String> supplierColumn;

    @FXML
    private TableColumn<CollectionRecord, BigDecimal> quantityColumn;

    @FXML
    private TableColumn<CollectionRecord, String> qualityColumn;

    @FXML
    private TableColumn<CollectionRecord, BigDecimal> rateColumn;

    @FXML
    private TableColumn<CollectionRecord, BigDecimal> expenseColumn;

    @FXML
    private TableColumn<CollectionRecord, String> statusColumn;

    @FXML
    private TextField supplierNameField;

    @FXML
    private TextField qualityGradeField;

    @FXML
    private TextField milkQuantityField;

    @FXML
    private TextField payoutRateField;

    @FXML
    private TextField totalExpenseField;

    @FXML
    private Label messageLabel;

    private final ObservableList<CollectionRecord> recordList =
            FXCollections.observableArrayList();

    private CollectionRecord selectedRecord;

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

        recordIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("recordId")
        );

        centerColumn.setCellValueFactory(
                new PropertyValueFactory<>("centerId")
        );

        supplierColumn.setCellValueFactory(
                new PropertyValueFactory<>("supplierName")
        );

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("milkQuantity")
        );

        qualityColumn.setCellValueFactory(
                new PropertyValueFactory<>("qualityGrade")
        );

        rateColumn.setCellValueFactory(
                new PropertyValueFactory<>("payoutRate")
        );

        expenseColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalExpense")
        );

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        collectionTable.setItems(recordList);

        collectionTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    selectedRecord = newValue;

                    if (newValue != null) {
                        displayRecordDetails(newValue);
                    } else {
                        clearRecordDetails();
                    }
                });

        clearRecordDetails();
    }

    // Search Collection Records
    @FXML
    private void searchCollectionRecordsRM() {

        String centerId = centerIdField.getText().trim();

        LocalDate collectionDate =
                collectionDatePicker.getValue();

        if (centerId.isEmpty()) {

            messageLabel.setText(
                    "Please enter Collection Center ID."
            );
            return;
        }

        if (collectionDate == null) {

            messageLabel.setText(
                    "Please select collection date."
            );
            return;
        }

        if (collectionDate.isAfter(LocalDate.now())) {

            messageLabel.setText(
                    "Collection date cannot be in the future."
            );
            return;
        }

        String sql =
                "SELECT RECORD_ID, CENTER_ID, SUPPLIER_NAME, " +
                        "MILK_QUANTITY, QUALITY_GRADE, PAYOUT_RATE, " +
                        "TOTAL_EXPENSE, STATUS " +
                        "FROM HRM_MILK_COLLECTION " +
                        "WHERE CENTER_ID = ? AND COLLECTION_DATE = ? " +
                        "ORDER BY RECORD_ID";

        recordList.clear();
        selectedRecord = null;
        clearRecordDetails();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, centerId);

            ps.setDate(2,
                    java.sql.Date.valueOf(collectionDate));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    CollectionRecord record =
                            new CollectionRecord(

                                    rs.getInt("RECORD_ID"),

                                    rs.getString("CENTER_ID"),

                                    rs.getString("SUPPLIER_NAME"),

                                    getDecimal(rs, "MILK_QUANTITY"),

                                    rs.getString("QUALITY_GRADE"),

                                    getDecimal(rs, "PAYOUT_RATE"),

                                    getDecimal(rs, "TOTAL_EXPENSE"),

                                    rs.getString("STATUS")
                            );

                    recordList.add(record);
                }
            }

            if (recordList.isEmpty()) {

                messageLabel.setText(
                        "No milk collection records found."
                );

            } else {

                messageLabel.setText(
                        recordList.size() +
                                " collection records loaded successfully."
                );
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // Read Decimal Safely
    private BigDecimal getDecimal(
            ResultSet rs, String columnName) throws SQLException {

        BigDecimal value = rs.getBigDecimal(columnName);

        return value == null ? BigDecimal.ZERO : value;
    }

    // Display Selected Record
    private void displayRecordDetails(CollectionRecord record) {

        supplierNameField.setText(record.getSupplierName());

        qualityGradeField.setText(record.getQualityGrade());

        milkQuantityField.setText(
                record.getMilkQuantity().toPlainString()
        );

        payoutRateField.setText(
                record.getPayoutRate().toPlainString()
        );

        totalExpenseField.setText(
                record.getTotalExpense().toPlainString()
        );

        messageLabel.setText(
                "Collection record selected successfully."
        );
    }

    // Validate Selected Record
    private boolean validateSelectedRecord() {

        if (selectedRecord == null) {

            messageLabel.setText(
                    "Please select a collection record first."
            );
            return false;
        }

        if (!"PENDING".equalsIgnoreCase(
                selectedRecord.getStatus())) {

            messageLabel.setText(
                    "Only pending expenses can be processed."
            );
            return false;
        }

        if (selectedRecord.getMilkQuantity()
                .compareTo(BigDecimal.ZERO) <= 0 ||
                selectedRecord.getPayoutRate()
                        .compareTo(BigDecimal.ZERO) <= 0) {

            messageLabel.setText(
                    "Invalid milk quantity or payout rate."
            );
            return false;
        }

        return true;
    }

    // Calculate Total Expense
    private BigDecimal calculateExpense() {

        return selectedRecord.getMilkQuantity()
                .multiply(selectedRecord.getPayoutRate())
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Approve Supplier Expense
    @FXML
    private void approveExpenseRM() {

        if (!validateSelectedRecord()) {
            return;
        }

        BigDecimal calculatedExpense = calculateExpense();

        if (calculatedExpense.compareTo(
                selectedRecord.getTotalExpense()) != 0) {

            messageLabel.setText(
                    "Expense mismatch! Expected: " +
                            calculatedExpense +
                            ". Please correct the collection record."
            );
            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Approve Supplier Expense");

        alert.setHeaderText("Confirm Expense Approval");

        alert.setContentText(
                "Supplier: " + selectedRecord.getSupplierName() +
                        "\nQuality Grade: " + selectedRecord.getQualityGrade() +
                        "\nTotal Expense: " + calculatedExpense +
                        "\n\nDo you want to approve this expense?"
        );

        if (alert.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {

            return;
        }

        String sql =
                "UPDATE HRM_MILK_COLLECTION " +
                        "SET STATUS = 'APPROVED' " +
                        "WHERE RECORD_ID = ? AND STATUS = 'PENDING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, selectedRecord.getRecordId());

            int result = ps.executeUpdate();

            if (result > 0) {

                selectedRecord.setStatus("APPROVED");

                collectionTable.refresh();

                messageLabel.setText(
                        "Supplier expense approved successfully!"
                );

            } else {

                messageLabel.setText(
                        "Record already processed or not found."
                );
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Approval Error: " + e.getMessage()
            );
        }
    }

    // Reject Supplier Expense
    @FXML
    private void rejectExpenseRM() {

        if (!validateSelectedRecord()) {
            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Reject Supplier Expense");

        alert.setHeaderText("Confirm Expense Rejection");

        alert.setContentText(
                "Are you sure you want to reject the expense for " +
                        selectedRecord.getSupplierName() + "?"
        );

        if (alert.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {

            return;
        }

        String sql =
                "UPDATE HRM_MILK_COLLECTION " +
                        "SET STATUS = 'REJECTED' " +
                        "WHERE RECORD_ID = ? AND STATUS = 'PENDING'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, selectedRecord.getRecordId());

            int result = ps.executeUpdate();

            if (result > 0) {

                selectedRecord.setStatus("REJECTED");

                collectionTable.refresh();

                messageLabel.setText(
                        "Supplier expense rejected successfully."
                );

            } else {

                messageLabel.setText(
                        "Record already processed or not found."
                );
            }

        } catch (SQLException e) {

            messageLabel.setText(
                    "Rejection Error: " + e.getMessage()
            );
        }
    }

    // Clear Details
    private void clearRecordDetails() {

        supplierNameField.clear();
        qualityGradeField.clear();
        milkQuantityField.clear();
        payoutRateField.clear();
        totalExpenseField.clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsRM() {

        centerIdField.clear();

        collectionDatePicker.setValue(null);

        collectionTable.getSelectionModel().clearSelection();

        recordList.clear();

        selectedRecord = null;

        clearRecordDetails();

        messageLabel.setText("All fields cleared.");
    }

    // Collection Record Model Class
    public static class CollectionRecord {

        private final int recordId;

        private final String centerId;
        private final String supplierName;

        private final BigDecimal milkQuantity;

        private final String qualityGrade;

        private final BigDecimal payoutRate;
        private final BigDecimal totalExpense;

        private String status;

        public CollectionRecord(
                int recordId,
                String centerId,
                String supplierName,
                BigDecimal milkQuantity,
                String qualityGrade,
                BigDecimal payoutRate,
                BigDecimal totalExpense,
                String status) {

            this.recordId = recordId;
            this.centerId = centerId;
            this.supplierName = supplierName;
            this.milkQuantity = milkQuantity;
            this.qualityGrade = qualityGrade;
            this.payoutRate = payoutRate;
            this.totalExpense = totalExpense;
            this.status = status;
        }

        public int getRecordId() {
            return recordId;
        }

        public String getCenterId() {
            return centerId;
        }

        public String getSupplierName() {
            return supplierName;
        }

        public BigDecimal getMilkQuantity() {
            return milkQuantity;
        }

        public String getQualityGrade() {
            return qualityGrade;
        }

        public BigDecimal getPayoutRate() {
            return payoutRate;
        }

        public BigDecimal getTotalExpense() {
            return totalExpense;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
