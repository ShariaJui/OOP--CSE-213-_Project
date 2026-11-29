
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.text.Text;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

import java.time.LocalDate;

public class LogEmployeeSafetyTrainingController {

    @FXML
    private ComboBox<String> trainingTopicComboBox;

    @FXML
    private DatePicker trainingDatePicker;

    @FXML
    private TextArea trainingDetailsArea;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Boolean> selectColumn;

    @FXML
    private TableColumn<Employee, String> idColumn;

    @FXML
    private TableColumn<Employee, String> nameColumn;

    @FXML
    private TableColumn<Employee, String> departmentColumn;

    @FXML
    private CheckBox selectAllCheckBox;

    @FXML
    private Text messageLabel;

    private ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    // Initialize
    @FXML
    public void initialize() {

        // Training Topics
        trainingTopicComboBox.setItems(
                FXCollections.observableArrayList(
                        "Fire Safety Training",
                        "First Aid Training",
                        "Workplace Safety Training",
                        "Machine Safety Training",
                        "Electrical Safety Training",
                        "Chemical Handling Safety",
                        "Emergency Evacuation Training"
                )
        );

        // Set Today's Date
        trainingDatePicker.setValue(LocalDate.now());

        // Connect Table Columns
        selectColumn.setCellValueFactory(
                data -> data.getValue().selectedProperty()
        );

        idColumn.setCellValueFactory(
                data -> data.getValue().idProperty()
        );

        nameColumn.setCellValueFactory(
                data -> data.getValue().nameProperty()
        );

        departmentColumn.setCellValueFactory(
                data -> data.getValue().departmentProperty()
        );

        // Enable Checkbox Editing
        employeeTable.setEditable(true);
        selectColumn.setEditable(true);

        selectColumn.setCellFactory(
                CheckBoxTableCell.forTableColumn(selectColumn)
        );

        employeeTable.setItems(employeeList);

        // Load Sample Employees
        loadEmployees();

        messageLabel.setText(
                "Select a training topic and participating employees."
        );
    }

    // Load Employees
    private void loadEmployees() {

        employeeList.add(new Employee(
                "EMP-101", "Rahim Ahmed", "Production"
        ));

        employeeList.add(new Employee(
                "EMP-102", "Karim Hasan", "Quality Control"
        ));

        employeeList.add(new Employee(
                "EMP-103", "Nusrat Jahan", "Sales"
        ));

        employeeList.add(new Employee(
                "EMP-104", "Sadia Akter", "Accounts"
        ));

        employeeList.add(new Employee(
                "EMP-105", "Tanvir Islam", "Production"
        ));
    }

    // Select All Employees
    @FXML
    private void selectAllEmployeesOA(ActionEvent event) {

        boolean selected = selectAllCheckBox.isSelected();

        for (Employee employee : employeeList) {
            employee.setSelected(selected);
        }

        employeeTable.refresh();
    }

    // Save Training Record
    @FXML
    private void saveTrainingOA(ActionEvent event) {

        String topic = trainingTopicComboBox.getValue();

        LocalDate trainingDate = trainingDatePicker.getValue();

        String details = trainingDetailsArea.getText().trim();

        // Validate Training Topic
        if (topic == null || topic.isEmpty()) {

            messageLabel.setText(
                    "Please select a training topic!"
            );
            return;
        }

        // Validate Date
        if (trainingDate == null) {

            messageLabel.setText(
                    "Please select a training date!"
            );
            return;
        }

        // Validate Participants
        ObservableList<Employee> selectedEmployees =
                FXCollections.observableArrayList();

        for (Employee employee : employeeList) {

            if (employee.isSelected()) {
                selectedEmployees.add(employee);
            }
        }

        if (selectedEmployees.isEmpty()) {

            messageLabel.setText(
                    "Please select at least one employee!"
            );
            return;
        }

        // Display Training Record
        System.out.println("EMPLOYEE SAFETY TRAINING RECORD");
        System.out.println("--------------------------------");

        System.out.println("Training Topic: " + topic);
        System.out.println("Training Date: " + trainingDate);
        System.out.println("Training Details: " + details);

        System.out.println("Participating Employees:");

        for (Employee employee : selectedEmployees) {

            System.out.println(
                    employee.getId() + " | " +
                            employee.getName() + " | " +
                            employee.getDepartment()
            );
        }

        System.out.println(
                "Total Participants: " + selectedEmployees.size()
        );

        System.out.println("--------------------------------");

        messageLabel.setText(
                "Training record saved successfully! Total Participants: "
                        + selectedEmployees.size()
        );
    }

    // Employee Model Class
    public static class Employee {

        private final StringProperty id;
        private final StringProperty name;
        private final StringProperty department;

        private final BooleanProperty selected;

        public Employee(
                String id,
                String name,
                String department) {

            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.department = new SimpleStringProperty(department);

            this.selected = new SimpleBooleanProperty(false);
        }

        public String getId() {
            return id.get();
        }

        public StringProperty idProperty() {
            return id;
        }

        public String getName() {
            return name.get();
        }

        public StringProperty nameProperty() {
            return name;
        }

        public String getDepartment() {
            return department.get();
        }

        public StringProperty departmentProperty() {
            return department;
        }

        public boolean isSelected() {
            return selected.get();
        }

        public void setSelected(boolean value) {
            selected.set(value);
        }

        public BooleanProperty selectedProperty() {
            return selected;
        }
    }
}
