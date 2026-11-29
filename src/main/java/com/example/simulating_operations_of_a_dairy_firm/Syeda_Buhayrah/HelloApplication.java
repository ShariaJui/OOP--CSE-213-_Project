package com.example.simulating_operations_of_a_dairy_firm;

import com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir.DataManager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        //DataManager.loadAllData();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/example/simulating_operations_of_a_dairy_firm/LoginView.fxml"
                )
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Dairy Firm Operations System");
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}