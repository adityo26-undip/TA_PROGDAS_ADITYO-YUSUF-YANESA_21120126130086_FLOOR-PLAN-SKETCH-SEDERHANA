package com.floorplansketch.gui;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.geometry.*;

import javax.swing.*;

public class LogPanel extends VBox {

    // Atribut
    private TextArea logArea;

    // Constructor
    public LogPanel() {

        // Membuat area log


        logArea = new TextArea();

        // Konfigurasi TextArea
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPromptText("Belum ada aktivitas.");

        // Memasukkan TextArea ke panel
        getChildren().add(logArea);

        // Mengatur ukuran panel
        setSpacing(15);
        setPadding(new Insets(15));
        setPrefWidth(140);
        setAlignment(Pos.CENTER);
    }

    // Menambahkan pesan ke log
    public void tambahLog(String pesan) {
        logArea.appendText(pesan + "\n");
    }

    // Menghapus seluruh pesan
    public void hapusLog() {
        logArea.clear();
    }
}
