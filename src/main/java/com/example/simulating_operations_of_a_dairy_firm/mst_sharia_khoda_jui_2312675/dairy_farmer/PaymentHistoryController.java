package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.PaymentHistory;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public class PaymentHistoryController {
    @javafx.fxml.FXML
    private TableColumn<PaymentHistory, Double> totalAmountTC;
    @javafx.fxml.FXML
    private TableView<PaymentHistory> viewPaymentHistoryTV;
    @javafx.fxml.FXML
    private TableColumn<PaymentHistory, Double> litersTC;
    @javafx.fxml.FXML
    private TableColumn<PaymentHistory, Double> rateTC;
    @javafx.fxml.FXML
    private DatePicker EndDateDP;
    @javafx.fxml.FXML
    private TableColumn<PaymentHistory, LocalDate> dateTC;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private Label paymentHistoryStatusLabel;

    ArrayList<PaymentHistory> paymentHistories;

    @javafx.fxml.FXML
    public void initialize(){
        paymentHistories = FileManager.readAllObjects("PaymentHistory.bin");

        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        litersTC.setCellValueFactory(new PropertyValueFactory<>("liters"));
        rateTC.setCellValueFactory(new PropertyValueFactory<>("rate"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        if (paymentHistories.isEmpty()){
            try {
                PaymentHistory p1 = new PaymentHistory(User.loggedInUserId,LocalDate.now().minusDays(2),25.0,55.0,1375.0);
                PaymentHistory p2 = new PaymentHistory(User.loggedInUserId,LocalDate.now().minusDays(1),30.0,55.0,1650.0);
                FileManager.appendObject("PaymentHistory.bin",p1);
                FileManager.appendObject("PaymentHistory.bin",p2);
                paymentHistories.add(p1);
                paymentHistories.add(p2);
            } catch (IOException ignored){}
        }
    }

    @javafx.fxml.FXML
    public void viewPaymentHistoryOA(ActionEvent actionEvent) {
        LocalDate start = startDateDP.getValue();
        LocalDate end = EndDateDP.getValue();

        if (start == null || end == null){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please select both Start Date and End Date." );
            return;
        }
        if (start.isAfter(end)){
            showAlert("Input Error", Alert.AlertType.WARNING, "Start Date cannot be after End Date." );
            return;
        }

        viewPaymentHistoryTV.getItems().clear();
        paymentHistories = FileManager.readAllObjects("PaymentHistory.bin");
        for (PaymentHistory p: paymentHistories){
            if (p.getFarmerId().equals(User.loggedInUserId) &&
            !p.getDate().isBefore(start) && !p.getDate().isAfter(end)){
                viewPaymentHistoryTV.getItems().add(p);
            }
        }
        paymentHistoryStatusLabel.setText("Record found: " + viewPaymentHistoryTV.getItems().size());
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent)  throws IOException {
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
