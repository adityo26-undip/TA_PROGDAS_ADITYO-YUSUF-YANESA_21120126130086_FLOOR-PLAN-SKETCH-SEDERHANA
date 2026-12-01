package com.floorplansketch.gui;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.geometry.*;
import javafx.scene.text.Font;

public class JudulTop extends Label {

    public JudulTop(){
        Label judul = new Label("FLOOR PLAN SKETCH");
        judul.setFont(Font.font("Arial", 16));
        judul.setAlignment(Pos.CENTER);

    }
}
