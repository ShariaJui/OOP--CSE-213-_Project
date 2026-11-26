
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DairyFirmApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Load all previously saved records
        DataManager.loadAllData();

        // Open the role selection screen
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("views/role-selection.fxml")
        );

        Scene scene = new Scene(loader.load(), 1100, 750);

        stage.setTitle("Dairy Firm Operations Management System");
        stage.setScene(scene);

        stage.setMinWidth(900);
        stage.setMinHeight(650);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
