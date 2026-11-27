package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ScheduleRouteTruckController {
    @javafx.fxml.FXML
    private TextField routeLocationTF;
    @javafx.fxml.FXML
    private DatePicker dailyRouteScheduleDateDP;
    @javafx.fxml.FXML
    private ComboBox driverIdCB;
    @javafx.fxml.FXML
    private Label confirmScheduleStatusLabel;
    @javafx.fxml.FXML
    private ComboBox truckIdCB;

    @javafx.fxml.FXML
    public void confirmRouteScheduleOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) {
    }
}
