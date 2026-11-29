package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;

import com.example.simulating_operations_of_a_dairy_firm.User;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.IssueFarmerReceipt;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.OrderCattleFeed;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.PaymentHistory;
import com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model.RecordMilkEntry;
import com.example.simulating_operations_of_a_dairy_firm.util.FileManager;


import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public class IssueReceiptController {
    @javafx.fxml.FXML
    private ComboBox<String> receiptFarmerIdCB;
    @javafx.fxml.FXML
    private TextArea receiptPreviewTA;

    ArrayList<RecordMilkEntry> milkEntryArrayList;
    ArrayList<IssueFarmerReceipt> receiptArrayList;

    @javafx.fxml.FXML
    public void initialize(){
        milkEntryArrayList = FileManager.readAllObjects("MilkCollection.bin");
        receiptArrayList = FileManager.readAllObjects("Receipt.bin");

        for (RecordMilkEntry entry : milkEntryArrayList){
            if (!receiptFarmerIdCB.getItems().contains(entry.getFarmerId())) {
                receiptFarmerIdCB.getItems().add(entry.getFarmerId());
            }
        }
        if (receiptFarmerIdCB.getItems().isEmpty()) {
            receiptFarmerIdCB.getItems().addAll("F-101", "F-102", "F-103", "F-104");
        }

    }

    @javafx.fxml.FXML
    public void issueReceiptOA(ActionEvent actionEvent) {
        String selectedFarmer = receiptFarmerIdCB.getValue();
        if (selectedFarmer == null){
            showAlert("Selection Error", Alert.AlertType.WARNING,"Please select a Farmer ID");
            return;
        }

        milkEntryArrayList = FileManager.readAllObjects("MilkCollection.bin");
        RecordMilkEntry targetEntry = null;
        for (int i = milkEntryArrayList.size() -1; i >= 0; i--) {
            if (milkEntryArrayList.get(i).getFarmerId().equals(selectedFarmer) && !milkEntryArrayList.get(i).isReceiptIssued()){
                targetEntry = milkEntryArrayList.get(i);
                break;
            }
        }

        if (targetEntry == null) {
            showAlert("Validation Error", Alert.AlertType.WARNING, "No un-receipted milk entry found for" + selectedFarmer + "." );
            return;
        }

        try {
            double rate = 55.0;
            double totalAmount = targetEntry.getMilkWeight() * rate;
            String receiptId = "REC-" + (1001 + receiptArrayList.size());

            IssueFarmerReceipt receipt = new IssueFarmerReceipt(receiptId, selectedFarmer, LocalDate.now(), targetEntry.getMilkWeight(), totalAmount);
            receiptArrayList.add(receipt);
            FileManager.overwriteAllObjects("Receipt.bin", receiptArrayList);

            targetEntry.setReceiptIssued(true);
            FileManager.overwriteAllObjects("MilkCollection.bin", milkEntryArrayList);

            PaymentHistory payment = new PaymentHistory(selectedFarmer, LocalDate.now(), targetEntry.getMilkWeight(),rate, totalAmount);
            receiptArrayList.add(receipt);
            FileManager.overwriteAllObjects("PaymentHistory.bin", receiptArrayList);


            String formattedReceipt =
                    "                                          \n"+
                    "         DAIRY COLLECTION RECEIPT         \n"+
                    "                                          \n"+
                    "Receipt ID     : " + receiptId +  "\n" +
                    "Date           : " + LocalDate.now() +  "\n" +
                    "Farmer ID      : " + selectedFarmer +  "\n" +
                    "Milk Weight    : " + targetEntry.getMilkWeight() +  "\n" +
                    "fat %          : " + targetEntry.getFatPercentage() +  "\n" +
                    "Rate per Liters: " + rate +  "BDT\n" +
                    "                                            \n" +
                    "Total Amount   : " + totalAmount +  "BDT\n" +
                    "                                               \n";
            receiptPreviewTA.setText(formattedReceipt);

            try (FileWriter fw = new FileWriter("data_dairy-farmer_milk-collection-officer_mst-sharia-khoda-jui/receipts.txt", true)){
                fw.write(formattedReceipt + "\n");
            }

            showAlert("Success", Alert.AlertType.INFORMATION, "Digital receipt issued successfully." );
        } catch (Exception e) {
            showAlert("File Error", Alert.AlertType.ERROR, "Unable to issue receipt.");
        }

    }

    @javafx.fxml.FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) throws IOException {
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

}

