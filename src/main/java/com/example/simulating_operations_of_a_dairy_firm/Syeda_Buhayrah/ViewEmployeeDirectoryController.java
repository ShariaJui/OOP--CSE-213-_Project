
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.stream.Collectors;

public class ViewEmployeeDirectoryController {

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<String> departmentComboBox;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, String> idColumn;

    @FXML
    private TableColumn<Employee, String> nameColumn;

    @FXML
    private TableColumn<Employee, String> departmentColumn;

    @FXML
    private TableColumn<Employee, String> positionColumn;

    @FXML
    private TableColumn<Employee, String> statusColumn;

    @FXML
    private Label countLabel;

    @FXML
    private Label messageLabel;

    private final ObservableList<Employee> allEmployees =
            FXCollections.observableArrayList();

    private final ObservableList<Employee> displayedEmployees =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Set table column values
        idColumn.setCellValueFactory(
                data -> data.getValue().idProperty()
        );

        nameColumn.setCellValueFactory(
                data -> data.getValue().nameProperty()
        );

        departmentColumn.setCellValueFactory(
                data -> data.getValue().departmentProperty()
        );

        positionColumn.setCellValueFactory(
                data -> data.getValue().positionProperty()
        );

        statusColumn.setCellValueFactory(
                data -> data.getValue().statusProperty()
        );

        // Department filter options
        departmentComboBox.setItems(
                FXCollections.observableArrayList(
                        "All Departments",
                        "Production",
                        "Quality Control",
                        "Sales",
                        "Accounts",
                        "Human Resources"
                )
        );

        departmentComboBox.setValue("All Departments");

        // Sample employee records
        allEmployees.addAll(
                new Employee("EMP-101", "Rahim Ahmed",
                        "Production", "Production Manager", "Active"),

                new Employee("EMP-102", "Karim Hasan",
                        "Quality Control", "Quality Inspector", "Active"),

                new Employee("EMP-103", "Nusrat Jahan",
                        "Sales", "Sales Executive", "Active"),

                new Employee("EMP-104", "Sadia Akter",
                        "Accounts", "Accountant", "Active"),

                new Employee("EMP-105", "Tanvir Islam",
                        "Production", "Machine Operator", "Active"),

                new Employee("EMP-106", "Ayesha Rahman",
                        "Human Resources", "HR Officer", "Inactive"),

                new Employee("EMP-107", "Fahim Chowdhury",
                        "Quality Control", "Quality Supervisor", "Active")
        );

        // Initially display active employees only
        displayedEmployees.setAll(
                allEmployees.stream()
                        .filter(e -> e.getStatus().equals("Active"))
                        .collect(Collectors.toList())
        );

        employeeTable.setItems(displayedEmployees);

        updateCount();
    }

    // Search employees by ID or name
    @FXML
    private void searchEmployeesOA() {
        applyFilters();
    }

    // Filter employees by department
    @FXML
    private void filterByDepartmentOA() {
        applyFilters();
    }

    // Apply search and department filters together
    private void applyFilters() {

        String searchText = searchField.getText() == null
                ? ""
                : searchField.getText().trim().toLowerCase();

        String selectedDepartment = departmentComboBox.getValue();

        displayedEmployees.setAll(
                allEmployees.stream()
                        .filter(e -> e.getStatus().equals("Active"))
                        .filter(e ->
                                e.getId().toLowerCase().contains(searchText)
                                        || e.getName().toLowerCase().contains(searchText)
                        )
                        .filter(e ->
                                selectedDepartment == null
                                        || selectedDepartment.equals("All Departments")
                                        || e.getDepartment().equals(selectedDepartment)
                        )
                        .collect(Collectors.toList())
        );

        updateCount();

        if (displayedEmployees.isEmpty()) {
            messageLabel.setText("No active employees found.");
        } else {
            messageLabel.setText("");
        }
    }

    // Clear search and reset filters
    @FXML
    private void clearSearchOA() {

        searchField.clear();
        departmentComboBox.setValue("All Departments");

        displayedEmployees.setAll(
                allEmployees.stream()
                        .filter(e -> e.getStatus().equals("Active"))
                        .collect(Collectors.toList())
        );

        updateCount();
        messageLabel.setText("");
    }

    // Update employee count
    private void updateCount() {
        countLabel.setText(
                "Total Active Employees: " + displayedEmployees.size()
        );
    }

    // Employee model class
    public static class Employee {

        private final javafx.beans.property.StringProperty id;
        private final javafx.beans.property.StringProperty name;
        private final javafx.beans.property.StringProperty department;
        private final javafx.beans.property.StringProperty position;
        private final javafx.beans.property.StringProperty status;

        public Employee(String id, String name, String department,
                        String position, String status) {

            this.id = new javafx.beans.property.SimpleStringProperty(id);
            this.name = new javafx.beans.property.SimpleStringProperty(name);
            this.department =
                    new javafx.beans.property.SimpleStringProperty(department);
            this.position =
                    new javafx.beans.property.SimpleStringProperty(position);
            this.status =
                    new javafx.beans.property.SimpleStringProperty(status);
        }

        public javafx.beans.property.StringProperty idProperty() {
            return id;
        }

        public javafx.beans.property.StringProperty nameProperty() {
            return name;
        }

        public javafx.beans.property.StringProperty departmentProperty() {
            return department;
        }

        public javafx.beans.property.StringProperty positionProperty() {
            return position;
        }

        public javafx.beans.property.StringProperty statusProperty() {
            return status;
        }

        public String getId() {
            return id.get();
        }

        public String getName() {
            return name.get();
        }

        public String getDepartment() {
            return department.get();
        }

        public String getStatus() {
            return status.get();
        }
    }
}
