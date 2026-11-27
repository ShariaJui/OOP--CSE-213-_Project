package com.example.simulating_operations_of_a_dairy_firm;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.text.Text;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class IssueIncidentReportController {

    @FXML
    private DatePicker incidentDatePicker;

    @FXML
    private ComboBox<String> incidentTypeComboBox;

    @FXML
    private TextField locationField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private TextArea actionsArea;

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
    private Label messageLabel;

    private final ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Incident types
        incidentTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Physical Injury",
                        "Machine Accident",
                        "Electrical Accident",
                        "Fire Incident",
                        "Chemical Exposure",
                        "Slip and Fall",
                        "Other"
                )
        );

        incidentDatePicker.setValue(LocalDate.now());

        // Table columns
        selectColumn.setCellValueFactory(
                cellData -> cellData.getValue().selectedProperty()
        );

        selectColumn.setCellFactory(
                CheckBoxTableCell.forTableColumn(selectColumn)
        );

        idColumn.setCellValueFactory(
                cellData -> cellData.getValue().idProperty()
        );

        nameColumn.setCellValueFactory(
                cellData -> cellData.getValue().nameProperty()
        );

        departmentColumn.setCellValueFactory(
                cellData -> cellData.getValue().departmentProperty()
        );

        employeeTable.setEditable(true);

        // Sample employee records
        employeeList.addAll(
                new Employee("EMP-101", "Rahim Ahmed", "Production"),
                new Employee("EMP-102", "Karim Hasan", "Quality Control"),
                new Employee("EMP-103", "Nusrat Jahan", "Sales"),
                new Employee("EMP-104", "Sadia Akter", "Accounts"),
                new Employee("EMP-105", "Tanvir Islam", "Production")
        );

        employeeTable.setItems(employeeList);
    }

    // Select or deselect all employees
    @FXML
    private void selectAllEmployeesOA() {

        boolean selected = selectAllCheckBox.isSelected();

        for (Employee employee : employeeList) {
            employee.setSelected(selected);
        }

        employeeTable.refresh();
    }

    // Save incident report
    @FXML
    private void saveIncidentReportOA() {

        LocalDate incidentDate = incidentDatePicker.getValue();
        String incidentType = incidentTypeComboBox.getValue();
        String location = locationField.getText().trim();
        String description = descriptionArea.getText().trim();
        String actions = actionsArea.getText().trim();

        // Validate required fields
        if (incidentDate == null ||
                incidentType == null ||
                location.isEmpty() ||
                description.isEmpty() ||
                actions.isEmpty()) {

            messageLabel.setText(
                    "Please complete all incident report fields."
            );
            return;
        }

        // Collect selected employees
        ObservableList<Employee> selectedEmployees =
                FXCollections.observableArrayList();

        for (Employee employee : employeeList) {
            if (employee.isSelected()) {
                selectedEmployees.add(employee);
            }
        }

        if (selectedEmployees.isEmpty()) {
            messageLabel.setText(
                    "Please select at least one involved staff member."
            );
            return;
        }

        // Display report in console
        System.out.println("===== INCIDENT REPORT =====");
        System.out.println("Incident Date: " + incidentDate);
        System.out.println("Incident Type: " + incidentType);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);

        System.out.println("Involved Staff:");

        for (Employee employee : selectedEmployees) {
            System.out.println(
                    employee.getId() + " - " +
                            employee.getName() + " - " +
                            employee.getDepartment()
            );
        }

        System.out.println("Immediate Actions Taken: " + actions);
        System.out.println("Total Involved Staff: " +
                selectedEmployees.size());

        System.out.println("============================");

        messageLabel.setText(
                "Incident report saved successfully!"
        );
    }

    // Employee model class
    public static class Employee {

        private final StringProperty id;
        private final StringProperty name;
        private final StringProperty department;
        private final BooleanProperty selected;

        public Employee(String id, String name, String department) {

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

        public void setSelected(boolean selected) {
            this.selected.set(selected);
        }

        public BooleanProperty selectedProperty() {
            return selected;
        }
    }
}
