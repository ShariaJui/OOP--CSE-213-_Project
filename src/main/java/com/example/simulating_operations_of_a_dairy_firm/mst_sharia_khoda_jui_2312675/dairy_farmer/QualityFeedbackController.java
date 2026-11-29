package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.QualityFeedBack;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class QualityFeedbackController {
    @javafx.fxml.FXML
    private TextArea qualityFeedbackTA;
    @javafx.fxml.FXML
    private Label qualityFeedbackStatus;

    ArrayList<QualityFeedBack> feedbackList;

    @javafx.fxml.FXML
    public void initialize() {
        feedbackList = FileManager.readAllObjects("QualityFeedback.bin");
    }

    @javafx.fxml.FXML
    public void sendQualityFeedbackOA(ActionEvent actionEvent) {
        String msg = qualityFeedbackTA.getText().trim();

        if (msg.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please enter a feedback message." );
            return;
        }
        try {
            QualityFeedBack fb =new QualityFeedBack(User.loggedInUserId,msg,LocalDateTime.now());
            feedbackList.add(fb);
            FileManager.appendObject("QualityFeedback.bin",fb);

            qualityFeedbackStatus.setText("Feedback Sent.");
            showAlert("Success", Alert.AlertType.INFORMATION, "Feedback sent successfully." );
            clear();
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to save feedback.");
        }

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
    public void clear(){
        qualityFeedbackTA.clear();
    }
}
