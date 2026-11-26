
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigation {

    private static final String VIEW_PATH = "views/";

    public static void navigate(Node node, String fxmlFile) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    Navigation.class.getResource(VIEW_PATH + fxmlFile)
            );

            Parent root = loader.load();

            Stage stage = (Stage) node.getScene().getWindow();

            Scene scene = new Scene(root, 1100, 750);

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
            System.out.println("Unable to open screen: " + fxmlFile);

        }
    }
}
