package com.assignment.tictactoe;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Appinitializer extends Application {


    @Override
    public void start(Stage stage) throws Exception {
        //fxml file
        Parent load = FXMLLoader.load(getClass().getResource("/view/BoardView.fxml"));
        Scene scene = new Scene(load);
        stage.setScene(scene);

        //For App logo
        Image image = new Image(getClass().getResourceAsStream("/image/XLogo.png"));
        stage.getIcons().add(image);

        stage.setTitle("TIC TAC TOE - XOXO");
        stage.setResizable(false);
        stage.show();

    }

    public static void main(String[] args) {

        launch(args);
    }
}
