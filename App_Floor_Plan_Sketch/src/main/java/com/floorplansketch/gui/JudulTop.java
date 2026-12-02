package com.floorplansketch.gui;

import javafx.css.converter.FontConverter;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.geometry.*;
import javafx.scene.text.*;

public class JudulTop extends Label {

    public JudulTop(){
        setText("FLOOR PLAN SKETCH");
        setFont(Font.font("Arial", FontWeight.BOLD , 16));
        setAlignment(Pos.CENTER);

        setMaxWidth(Double.MAX_VALUE);
        setPadding(new Insets(15));

    }
}
