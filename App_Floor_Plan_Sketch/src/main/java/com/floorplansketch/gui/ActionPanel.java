package com.floorplansketch.gui;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.*;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ActionPanel extends VBox {

    // Atribut
    private DrawingController drawing;
    private DrawingCanvas canvas;
    private LogPanel log;

    private Button undoButton;
    private Button redoButton;

    private ComboBox<String> addComboBox;

    private Button selectButton;
    private Button moveButton;
    private Button deleteButton;

    // Constructor
    public ActionPanel(DrawingController drawing,
                       DrawingCanvas canvas,
                       LogPanel log) {

        this.drawing = drawing;
        this.canvas = canvas;
        this.log = log;

        // Konfigurasi panel
        setSpacing(15);
        setPadding(new Insets(15));
        setPrefWidth(160);

        // Menampilkan menu utama
        tampilkanMenuUtama();
    }

    // Menampilkan menu utama
    private void tampilkanMenuUtama() {

        getChildren().clear();

        // Tombol Undo dan Redo
        undoButton = new Button("Undo");
        redoButton = new Button("Redo");

        HBox historyPanel = new HBox(10);
        historyPanel.getChildren().addAll(
                undoButton, redoButton
        );

        // Dropdown Add Component
        addComboBox = new ComboBox<>();

        addComboBox.getItems().addAll(
                "Ruang",
                "Pintu",
                "Jendela"
        );

        addComboBox.setPromptText("Add Component");
        addComboBox.setMaxWidth(Double.MAX_VALUE);

        // Tombol Select, Move, dan Delete
        selectButton = new Button("Select");
        moveButton = new Button("Move");
        deleteButton = new Button("Delete");

        selectButton.setMaxWidth(Double.MAX_VALUE);
        moveButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setMaxWidth(Double.MAX_VALUE);

        // Memasukkan komponen ke panel
        getChildren().addAll(
                historyPanel,
                addComboBox,
                selectButton,
                moveButton,
                deleteButton
        );

        // Event dropdown
        addComboBox.setOnAction(e -> {

            String pilihan = addComboBox.getValue();

            if ("Ruang".equals(pilihan)) {
                tampilkanFormRuang();
            }
            else if ("Pintu".equals(pilihan)) {
                tampilkanFormPintu();
            }
            else if ("Jendela".equals(pilihan)) {
                tampilkanFormJendela();
            }
        });

        // Event Undo
        undoButton.setOnAction(e -> {

            if (drawing.undo()) {
                canvas.renderKomponen();
                log.tambahLog("Undo berhasil.");
            }
            else {
                log.tambahLog("Undo gagal.");
            }
        });

        // Event Redo
        redoButton.setOnAction(e -> {

            if (drawing.redo()) {
                canvas.renderKomponen();
                log.tambahLog("Redo berhasil.");
            }
            else {
                log.tambahLog("Redo gagal.");
            }
        });
    }

    // Membuat form input

    // Membuat form input
    private void buatForm(String judul,
                          boolean menggunakanOrientasi,
                          String tipe) {

        getChildren().clear();

        Label judulLabel = new Label("Add " + judul);

        // Input posisi
        TextField xInput = new TextField();
        TextField yInput = new TextField();

        xInput.setPromptText("Posisi X");
        yInput.setPromptText("Posisi Y");

        // Input ukuran khusus Ruang
        TextField lebarInput;
        TextField tinggiInput;

        if ("Ruang".equals(tipe)) {

            lebarInput = new TextField();
            tinggiInput = new TextField();

            lebarInput.setPromptText("Lebar");
            tinggiInput.setPromptText("Tinggi");
        } else {
            tinggiInput = null;
            lebarInput = null;
        }

        // Grid input
        GridPane inputGrid = new GridPane();

        inputGrid.setHgap(8);
        inputGrid.setVgap(10);

        inputGrid.add(new Label("Posisi X"), 0, 0);
        inputGrid.add(xInput, 1, 0);

        inputGrid.add(new Label("Posisi Y"), 0, 1);
        inputGrid.add(yInput, 1, 1);

        // Menampilkan ukuran hanya untuk Ruang
        if ("Ruang".equals(tipe)) {

            inputGrid.add(new Label("Lebar"), 0, 2);
            inputGrid.add(lebarInput, 1, 2);

            inputGrid.add(new Label("Tinggi"), 0, 3);
            inputGrid.add(tinggiInput, 1, 3);
        }

        // Input orientasi
        ComboBox<String> orientasiInput = null;

        if (menggunakanOrientasi) {

            orientasiInput = new ComboBox<>();

            orientasiInput.getItems().addAll(
                    "Horizontal",
                    "Vertikal"
            );

            orientasiInput.setPromptText("Orientasi");

            int barisOrientasi = "Ruang".equals(tipe) ? 4 : 2;

            inputGrid.add(
                    new Label("Orientasi"),
                    0,
                    barisOrientasi
            );

            inputGrid.add(
                    orientasiInput,
                    1,
                    barisOrientasi
            );
        }

        // Tombol Add dan Cancel
        Button addButton = new Button("Add");
        Button cancelButton = new Button("Cancel");

        HBox buttonPanel = new HBox(10);

        buttonPanel.getChildren().addAll(
                addButton,
                cancelButton
        );

        // Memasukkan komponen ke panel
        getChildren().addAll(
                judulLabel,
                inputGrid,
                buttonPanel
        );

        // Event Add
        ComboBox<String> finalOrientasiInput = orientasiInput;

        addButton.setOnAction(e -> {

            // Memeriksa input posisi
            if (!angkaValid(xInput.getText())
                    || !angkaValid(yInput.getText())) {

                log.tambahLog("Input posisi tidak valid.");
                return;
            }

            double x = Double.parseDouble(xInput.getText());
            double y = Double.parseDouble(yInput.getText());

            double lebar = 0;
            double tinggi = 0;

            // Validasi ukuran khusus Ruang
            if ("Ruang".equals(tipe)) {

                if (!angkaValid(lebarInput.getText())
                        || !angkaValid(tinggiInput.getText())) {

                    log.tambahLog("Input ukuran tidak valid.");
                    return;
                }

                lebar = Double.parseDouble(lebarInput.getText());
                tinggi = Double.parseDouble(tinggiInput.getText());

                if (lebar <= 0 || tinggi <= 0) {

                    log.tambahLog(
                            "Ukuran komponen harus lebih dari 0."
                    );

                    return;
                }
            }

            // Membuat objek komponen
            Komponen komponen = null;

            if ("Ruang".equals(tipe)) {

                komponen = new Ruang(lebar, tinggi);
            }
            else if ("Pintu".equals(tipe)) {

                if (finalOrientasiInput.getValue() == null) {

                    log.tambahLog("Orientasi belum dipilih.");
                    return;
                }

                komponen = new Pintu(
                        finalOrientasiInput.getValue()
                );
            }
            else if ("Jendela".equals(tipe)) {

                if (finalOrientasiInput.getValue() == null) {

                    log.tambahLog("Orientasi belum dipilih.");
                    return;
                }

                komponen = new Jendela(
                        finalOrientasiInput.getValue()
                );
            }

            // Mengatur posisi komponen
            komponen.setPosisi(x, y);

            // Menambahkan komponen
            if (drawing.tambahKomponen(komponen)) {

                canvas.renderKomponen();

                log.tambahLog(
                        tipe + " berhasil ditambahkan."
                );

                tampilkanMenuUtama();
            }
            else {

                log.tambahLog(
                        tipe + " gagal ditambahkan."
                );
            }
        });

        // Event Cancel
        cancelButton.setOnAction(e -> {
            tampilkanMenuUtama();
        });
    }


    // Form Ruang
    private void tampilkanFormRuang() {
        buatForm("Ruang", false, "Ruang");
    }

    // Form Pintu
    private void tampilkanFormPintu() {
        buatForm("Pintu", true, "Pintu");
    }

    // Form Jendela
    private void tampilkanFormJendela() {
        buatForm("Jendela", true, "Jendela");
    }

    // Memeriksa format angka
    private boolean angkaValid(String input) {

        return input.matches("-?\\d+(\\.\\d+)?");
    }
}