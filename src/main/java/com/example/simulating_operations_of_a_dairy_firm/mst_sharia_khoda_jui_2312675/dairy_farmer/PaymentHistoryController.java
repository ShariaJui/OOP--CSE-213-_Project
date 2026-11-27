package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class PaymentHistoryController {
    @javafx.fxml.FXML
    private TableColumn totalAmountTC;
    @javafx.fxml.FXML
    private TableView viewPaymentHistoryTV;
    @javafx.fxml.FXML
    private TableColumn litersTC;
    @javafx.fxml.FXML
    private TableColumn rateTC;
    @javafx.fxml.FXML
    private DatePicker EndDateDP;
    @javafx.fxml.FXML
    private TableColumn dateTC;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private Label paymentHistoryStatusLabel;

    @javafx.fxml.FXML
    public void viewPaymentHistoryOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) {
    }
}
