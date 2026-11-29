package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class LogFactoryFuelExpenseController {

    @FXML
    private DatePicker expenseDatePicker;

    @FXML
    private ComboBox<String> equipmentTypeComboBox;

    @FXML
    private ComboBox<String> unitIdComboBox;

    @FXML
    private ComboBox<String> fuelTypeComboBox;

    @FXML
    private TextField consumptionField;

    @FXML
    private TextField unitPriceField;

    @FXML
    private TextField totalCostField;

    @FXML
    private TableView<FuelExpenseRecord> fuelExpenseTableView;

    @FXML
    private TableColumn<FuelExpenseRecord, String> expenseIdColumn;

    @FXML
    private TableColumn<FuelExpenseRecord, LocalDate> dateColumn;

    @FXML
    private TableColumn<FuelExpenseRecord, String> unitIdColumn;

    @FXML
    private TableColumn<FuelExpenseRecord, String> fuelTypeColumn;

    @FXML
    private TableColumn<FuelExpenseRecord, Double> quantityColumn;

    @FXML
    private TableColumn<FuelExpenseRecord, Double> totalCostColumn;

    @FXML
    private Label messageLabel;

    private final ObservableList<FuelExpenseRecord> fuelExpenseList =
            FXCollections.observableArrayList();

    private int expenseCounter = 103;

    @FXML
    public void initialize() {

        LocalDate today = LocalDate.now();

        // Equipment / Vehicle Categories
        equipmentTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Factory Generator",
                        "Delivery Vehicle"
                )
        );

        // Unit / Vehicle ID Options
        unitIdComboBox.setItems(
                FXCollections.observableArrayList(
                        "GEN-01 (Main Plant)",
                        "GEN-02 (Chilling Unit)",
                        "TRK-101 (Dhaka Route)",
                        "TRK-102 (Gazipur Route)",
                        "VAN-201 (Local Delivery)"
                )
        );

        // Fuel Type Options
        fuelTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "DIESEL",
                        "CNG / GAS",
                        "OCTANE"
                )
        );

        expenseDatePicker.setValue(today);

        // Bind Table Columns
        expenseIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("expenseId"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        unitIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("unitId"));

        fuelTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("fuelType"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("consumption"));

        totalCostColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalCost"));

        // Sample Initial Records
        fuelExpenseList.addAll(
                new FuelExpenseRecord("FUEL-101", today,
                        "Factory Generator", "GEN-01 (Main Plant)",
                        "DIESEL", 45.0, 109.00, 4905.00),

                new FuelExpenseRecord("FUEL-102", today,
                        "Delivery Vehicle", "TRK-101 (Dhaka Route)",
                        "CNG / GAS", 60.0, 43.00, 2580.00)
        );

        fuelExpenseTableView.setItems(fuelExpenseList);
    }

    // Validate Input Fields
    private boolean validateFields() {

        if (expenseDatePicker.getValue() == null) {

            messageLabel.setText("Please select an expense date.");
            return false;
        }

        if (equipmentTypeComboBox.getValue() == null
                || equipmentTypeComboBox.getValue().isEmpty()) {

            messageLabel.setText(
                    "Please select Equipment / Vehicle type.");
            return false;
        }

        if (unitIdComboBox.getValue() == null
                || unitIdComboBox.getValue().isEmpty()) {

            messageLabel.setText(
                    "Please select a Unit / Vehicle ID.");
            return false;
        }

        if (fuelTypeComboBox.getValue() == null
                || fuelTypeComboBox.getValue().isEmpty()) {

            messageLabel.setText("Please select a Fuel Type.");
            return false;
        }

        try {

            double consumption = Double.parseDouble(
                    consumptionField.getText().trim());

            double unitPrice = Double.parseDouble(
                    unitPriceField.getText().trim());

            if (consumption <= 0) {

                messageLabel.setText(
                        "Fuel consumption must be greater than zero.");
                return false;
            }

            if (unitPrice <= 0) {

                messageLabel.setText(
                        "Unit price must be greater than zero.");
                return false;
            }

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Please enter valid numeric values for consumption and unit price.");
            return false;
        }

        return true;
    }

    // Calculate Total Fuel Cost
    @FXML
    private void calculateFuelCostOA() {

        if (!validateFields()) {
            return;
        }

        double consumption = Double.parseDouble(
                consumptionField.getText().trim());

        double unitPrice = Double.parseDouble(
                unitPriceField.getText().trim());

        double totalCost = consumption * unitPrice;

        totalCostField.setText(String.format("%.2f", totalCost));

        messageLabel.setText("Total fuel cost calculated successfully.");
    }

    // Log Factory Fuel Expense Record
    @FXML
    private void logFuelExpenseOA() {

        if (!validateFields()) {
            return;
        }

        if (totalCostField.getText().trim().isEmpty()) {

            calculateFuelCostOA();

            if (totalCostField.getText().trim().isEmpty()) {
                return;
            }
        }

        LocalDate date = expenseDatePicker.getValue();
        String equipmentType = equipmentTypeComboBox.getValue();
        String unitId = unitIdComboBox.getValue();
        String fuelType = fuelTypeComboBox.getValue();

        double consumption = Double.parseDouble(
                consumptionField.getText().trim());

        double unitPrice = Double.parseDouble(
                unitPriceField.getText().trim());

        double totalCost = consumption * unitPrice;

        String expenseId = "FUEL-" + expenseCounter++;

        FuelExpenseRecord record = new FuelExpenseRecord(
                expenseId,
                date,
                equipmentType,
                unitId,
                fuelType,
                consumption,
                unitPrice,
                totalCost
        );

        fuelExpenseList.add(record);

        messageLabel.setText(
                "Fuel expense (" + expenseId + ") logged successfully!");

        // Display Logged Expense in Console
        System.out.println("===== FACTORY FUEL EXPENSE LOGGED =====");
        System.out.println("Expense ID: " + record.getExpenseId());
        System.out.println("Date: " + record.getDate());
        System.out.println("Equipment / Vehicle: " + record.getEquipmentType());
        System.out.println("Unit ID: " + record.getUnitId());
        System.out.println("Fuel Type: " + record.getFuelType());
        System.out.println("Consumption: " + record.getConsumption());
        System.out.println("Unit Price (BDT): " + record.getUnitPrice());
        System.out.println("Total Cost (BDT): " + record.getTotalCost());
        System.out.println("=======================================");

        clearInputFields();
    }

    // Clear Form Input Fields
    private void clearInputFields() {

        equipmentTypeComboBox.setValue(null);
        unitIdComboBox.setValue(null);
        fuelTypeComboBox.setValue(null);
        consumptionField.clear();
        unitPriceField.clear();
        totalCostField.clear();
    }

    // Clear All Fields
    @FXML
    private void clearFieldsOA() {

        expenseDatePicker.setValue(LocalDate.now());
        clearInputFields();
        messageLabel.setText("");
    }

    // Fuel Expense Record Model Class
    public static class FuelExpenseRecord {

        private final String expenseId;
        private final LocalDate date;
        private final String equipmentType;
        private final String unitId;
        private final String fuelType;
        private final double consumption;
        private final double unitPrice;
        private final double totalCost;

        public FuelExpenseRecord(String expenseId,
                                 LocalDate date,
                                 String equipmentType,
                                 String unitId,
                                 String fuelType,
                                 double consumption,
                                 double unitPrice,
                                 double totalCost) {

            this.expenseId = expenseId;
            this.date = date;
            this.equipmentType = equipmentType;
            this.unitId = unitId;
            this.fuelType = fuelType;
            this.consumption = consumption;
            this.unitPrice = unitPrice;
            this.totalCost = totalCost;
        }

        public String getExpenseId() {
            return expenseId;
        }

        public LocalDate getDate() {
            return date;
        }

        public String getEquipmentType() {
            return equipmentType;
        }

        public String getUnitId() {
            return unitId;
        }

        public String getFuelType() {
            return fuelType;
        }

        public double getConsumption() {
            return consumption;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public double getTotalCost() {
            return totalCost;
        }
    }
}