
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.text.Text;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDate;

public class DailyAttendanceController {

    @FXML
    private DatePicker attendanceDatePicker;

    @FXML
    private TableView<Employee> attendanceTable;

    @FXML
    private TableColumn<Employee, String> idColumn;

    @FXML
    private TableColumn<Employee, String> nameColumn;

    @FXML
    private TableColumn<Employee, String> departmentColumn;

    @FXML
    private TableColumn<Employee, String> statusColumn;

    @FXML
    private Text messageLabel;

    private ObservableList<Employee> employeeList =
            FXCollections.observableArrayList();

    // Initialize Table
    @FXML
    public void initialize() {

        attendanceDatePicker.setValue(LocalDate.now());

        idColumn.setCellValueFactory(
                data -> data.getValue().idProperty()
        );

        nameColumn.setCellValueFactory(
                data -> data.getValue().nameProperty()
        );

        departmentColumn.setCellValueFactory(
                data -> data.getValue().departmentProperty()
        );

        statusColumn.setCellValueFactory(
                data -> data.getValue().statusProperty()
        );

        attendanceTable.setItems(employeeList);

        // Enable editing of attendance status
        attendanceTable.setEditable(true);
        statusColumn.setEditable(true);

        statusColumn.setCellFactory(
                ComboBoxTableCell.forTableColumn(
                        "Present", "Absent", "On Leave"
                )
        );

        statusColumn.setOnEditCommit(event -> {
            Employee employee = event.getRowValue();
            employee.setStatus(event.getNewValue());
        });

        messageLabel.setText("Select a date and load employees.");
    }

    // Load Employees
    @FXML
    private void loadEmployeesOA(ActionEvent event) {

        if (attendanceDatePicker.getValue() == null) {
            messageLabel.setText("Please select a date!");
            return;
        }

        employeeList.clear();

        // Sample Employee Data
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

        messageLabel.setText(
                employeeList.size() + " employees loaded successfully!"
        );
    }

    // Mark All Present
    @FXML
    private void markAllPresentOA(ActionEvent event) {

        if (employeeList.isEmpty()) {
            messageLabel.setText("Please load employees first!");
            return;
        }

        for (Employee employee : employeeList) {
            employee.setStatus("Present");
        }

        attendanceTable.refresh();

        messageLabel.setText(
                "All employees marked as Present!"
        );
    }

    // Save Attendance
    @FXML
    private void saveAttendanceOA(ActionEvent event) {

        if (attendanceDatePicker.getValue() == null) {
            messageLabel.setText("Please select a date!");
            return;
        }

        if (employeeList.isEmpty()) {
            messageLabel.setText("Please load employees first!");
            return;
        }

        System.out.println("Attendance Date: "
                + attendanceDatePicker.getValue());

        System.out.println("--------------------------------");

        for (Employee employee : employeeList) {

            System.out.println(
                    employee.getId() + " | "
                            + employee.getName() + " | "
                            + employee.getDepartment() + " | "
                            + employee.getStatus()
            );
        }

        System.out.println("--------------------------------");

        messageLabel.setText(
                "Attendance saved successfully for "
                        + attendanceDatePicker.getValue() + "!"
        );
    }

    // Employee Model
    public static class Employee {

        private final StringProperty id;
        private final StringProperty name;
        private final StringProperty department;
        private final StringProperty status;

        public Employee(String id, String name, String department) {

            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.department = new SimpleStringProperty(department);
            this.status = new SimpleStringProperty("Present");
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

        public String getStatus() {
            return status.get();
        }

        public void setStatus(String value) {
            status.set(value);
        }

        public StringProperty statusProperty() {
            return status;
        }
    }
}
