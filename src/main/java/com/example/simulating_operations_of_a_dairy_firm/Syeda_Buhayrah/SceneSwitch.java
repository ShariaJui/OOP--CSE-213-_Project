
package com.example.simulating_operations_of_a_dairy_firm.Syeda_Buhayrah;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public final class SceneSwitch {

    private static final String FXML_BASE =
            "/com/example/simulating_operations_Syeda_Buhayrah/";

    private SceneSwitch() {
    }

    // Load any FXML file
    public static Parent load(String fxmlFileName) throws IOException {

        URL url = SceneSwitch.class.getResource(
                FXML_BASE + fxmlFileName
        );

        if (url == null) {
            throw new IOException(
                    "FXML file not found: " + fxmlFileName
            );
        }

        return FXMLLoader.load(url);
    }

    // Switch from current scene to another FXML scene
    public static void switchScene(
            Node currentNode,
            String fxmlFileName,
            String title,
            double width,
            double height
    ) throws IOException {

        Parent root = load(fxmlFileName);

        Stage stage = (Stage) currentNode
                .getScene()
                .getWindow();

        stage.setScene(new Scene(root, width, height));
        stage.setTitle(title);
        stage.centerOnScreen();
    }
}
