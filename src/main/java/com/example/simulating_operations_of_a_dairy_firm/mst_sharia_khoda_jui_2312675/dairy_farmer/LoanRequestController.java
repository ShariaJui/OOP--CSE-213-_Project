package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.LoanRequest;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.ReportHealthConcern;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.SupplyRawMilk;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;


public class LoanRequestController {
    @javafx.fxml.FXML
    private TableColumn<LoanRequest, String> termsTC;
    @javafx.fxml.FXML
    private ComboBox<String> repaymentTermsCB;
    @javafx.fxml.FXML
    private TextField loanAmountTF;
    @javafx.fxml.FXML
    private TableView<LoanRequest> loanRequestTV;
    @javafx.fxml.FXML
    private TableColumn<LoanRequest, String> requestLoanIdTC;
    @javafx.fxml.FXML
    private TableColumn<LoanRequest, String> loanStatusTC;
    @javafx.fxml.FXML
    private Label submitLoanStatusLabel;
    @javafx.fxml.FXML
    private TableColumn<LoanRequest, Double> loanAmountTC;

    ArrayList<LoanRequest> loanRequests;


    @javafx.fxml.FXML
    public void initialize(){
        loanRequests = FileManager.readAllObjects("LoanRequest.bin");
        repaymentTermsCB.getItems().addAll("3 Months", "6 Months", "12 Months");

        requestLoanIdTC.setCellValueFactory(new PropertyValueFactory<>("requestLoanId"));
        loanAmountTC.setCellValueFactory(new PropertyValueFactory<>("loanAmount"));
        termsTC.setCellValueFactory(new PropertyValueFactory<>("terms"));
        loanStatusTC.setCellValueFactory(new PropertyValueFactory<>("loanStatus"));

        for (LoanRequest lr : loanRequests){
            if (lr.getFarmerId().equals(User.loggedInUserId)) {
                loanRequestTV.getItems().add(lr);
            }
        }
    }

    @javafx.fxml.FXML
    public void submitLoanRequestOA(ActionEvent actionEvent) {
        String terms = repaymentTermsCB.getValue();
        String amountText = loanAmountTF.getText().trim();


        if (terms == null || amountText.isEmpty()){
            showAlert("Input Error", Alert.AlertType.WARNING, "Please enter loan amount and select repayment terms." );
            return;
        }
        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0){
                showAlert("Validation Error", Alert.AlertType.WARNING, "Loan amount must be positive." );
                return;
            }

            String reqId = "REQ-" + (1001 + loanRequests.size());
            LoanRequest request = new LoanRequest(reqId, User.loggedInUserId, amount, terms, "Pending Approval");
            loanRequests.add(request);
            FileManager.appendObject("LoanRequest.bin",request);

            submitLoanStatusLabel.setText("ID: "+ reqId);
            loanRequestTV.getItems().add(request);
            showAlert("Success", Alert.AlertType.INFORMATION, "Loan Request Submitted. Request ID: "+ reqId );
            clear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", Alert.AlertType.WARNING, "Requested amount must be numeric ." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to save loan request.");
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
        loanAmountTF.clear();
        repaymentTermsCB.setValue(null);
    }
}
