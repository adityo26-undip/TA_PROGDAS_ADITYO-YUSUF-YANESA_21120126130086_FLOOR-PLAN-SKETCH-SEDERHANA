
package com.floorplansketch.gui;

import com.floorplansketch.handler.DrawingController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainGUI extends Application {

    private DrawingController drawing;
    @Override
    public void start(Stage stage) {

        // Object Logic buat canvas stuff
        drawing = new DrawingController();

        // Layout utama
        BorderPane root = new BorderPane();

        // Membuat panel
        LogPanel log = new LogPanel();
        InfoPanel info = new InfoPanel();
        DrawingCanvas canvas = new DrawingCanvas(drawing);
        ActionPanel action = new ActionPanel(drawing, canvas, log, info);
        JudulTop judul = new JudulTop();


        // Memasang panel
        root.setLeft(log);
        root.setCenter(canvas);
        root.setRight(action);
        root.setBottom(info);
        root.setTop(judul);

        // Membuat Scene
        Scene scene = new Scene(root, 700, 500);

        stage.setTitle("Floor Plan Sketch");
        stage.setScene(scene);
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
