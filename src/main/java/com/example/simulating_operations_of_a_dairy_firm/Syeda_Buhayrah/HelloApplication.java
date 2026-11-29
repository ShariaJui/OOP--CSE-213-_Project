package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir.DataManager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        DataManager.loadAllData();

        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource(
                        "/com/example/simulating_operations_of_a_dairy_firm/Ahsanul_Kabir/views/sign-in.fxml"
                )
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