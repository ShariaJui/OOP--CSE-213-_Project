package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.CollectionSchedule;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.PaymentHistory;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CollectionScheduleController {
    @javafx.fxml.FXML
    private TableColumn<CollectionSchedule, String> visitTimeTC;
    @javafx.fxml.FXML
    private TableColumn<CollectionSchedule, LocalDate> visitDateTC;
    @javafx.fxml.FXML
    private TableColumn<CollectionSchedule, String> truckIdTC;
    @javafx.fxml.FXML
    private TableView<CollectionSchedule> collectionScheduleTV;
    @javafx.fxml.FXML
    private TableColumn<CollectionSchedule, String> routeTC;

    ArrayList<CollectionSchedule> schedules;

    @javafx.fxml.FXML
    public void initialize(){
        schedules = FileManager.readAllObjects("TruckSchedule.bin");

        truckIdTC.setCellValueFactory(new PropertyValueFactory<>("truckId"));
        routeTC.setCellValueFactory(new PropertyValueFactory<>("routeZone"));
        visitDateTC.setCellValueFactory(new PropertyValueFactory<>("visitDate"));
        visitTimeTC.setCellValueFactory(new PropertyValueFactory<>("visitTime"));

        if (schedules.isEmpty()){
            try {
                CollectionSchedule s1 = new CollectionSchedule("TRK-101", "DRV-01","Zone-A(Savar)",LocalDate.now().plusDays(1),"07:30 AM");
                FileManager.appendObject("TruckSchedule.bin",s1);
                schedules.add(s1);
            } catch (IOException ignored){}
        }
        collectionScheduleTV.getItems().addAll(schedules);
    }

    @javafx.fxml.FXML
    public void refreshCollectionScheduleOA(ActionEvent actionEvent) {
        collectionScheduleTV.getItems().clear();
        schedules = FileManager.readAllObjects("TruckSchedule.bin");
        collectionScheduleTV.getItems().addAll(schedules);
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_dairy_firm/mst_sharia_khoda_jui_2312675_fxml-views/DairyFarmerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Dairy Farmer Dashboard");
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
}
