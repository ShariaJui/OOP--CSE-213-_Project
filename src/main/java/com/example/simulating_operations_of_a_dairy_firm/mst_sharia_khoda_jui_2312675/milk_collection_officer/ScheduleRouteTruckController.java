package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.CollectionSchedule;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.MaintenanceIssue;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.ScheduleRouteTruck;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ScheduleRouteTruckController {
    @javafx.fxml.FXML
    private TextField routeLocationTF;
    @javafx.fxml.FXML
    private DatePicker dailyRouteScheduleDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> driverIdCB;
    @javafx.fxml.FXML
    private Label confirmScheduleStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> truckIdCB;

    ArrayList<ScheduleRouteTruck> truckArrayList;


    @javafx.fxml.FXML
    public void initialize(){
        truckArrayList = FileManager.readAllObjects("RouteTruck.bin");
        truckIdCB.getItems().addAll("TRK-101", "TRK-102", "TRK-103", "TRK-104");
        driverIdCB.getItems().addAll("DRV-01", "DRV-02", "DRV-03", "DRV-04");
    }

    @javafx.fxml.FXML
    public void confirmRouteScheduleOA(ActionEvent actionEvent) {
        String truckId = truckIdCB.getValue();
        String driverId = driverIdCB.getValue();
        String route = routeLocationTF.getText().trim();
        LocalDate date = dailyRouteScheduleDateDP.getValue();


        if (truckId == null || driverId == null || route.isEmpty() || date == null ){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please make all selections and fill all fields" );
            return;
        }
        try {
            ScheduleRouteTruck schedule = new ScheduleRouteTruck(truckId, driverId, route,date);
            truckArrayList.add(schedule);
            FileManager.appendObject("RouteTruck.bin",schedule);

            CollectionSchedule farmerViewSchedule = new CollectionSchedule(truckId, driverId, route,date, "08:00 AM");
            FileManager.appendObject("TruckSchedule.bin",farmerViewSchedule);

            confirmScheduleStatusLabel.setText("Trucked Scheduled");
            showAlert("Success", Alert.AlertType.INFORMATION, "Route track schedule successfully " );
            clear();
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to save truck schedule");
        }

    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent)  throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/MilkCollectionOfficerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Milk Collection Officer Dashboard");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            showAlert("Navigation Error",Alert.AlertType.ERROR,"Unable to load the dashboard.");
        }

    }
    private void showAlert(String title, Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public void clear(){
        truckIdCB.setValue(null);
        driverIdCB.setValue(null);
        routeLocationTF.clear();
        dailyRouteScheduleDateDP.setValue(null);
    }
}
