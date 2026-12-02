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

    private InfoPanel info;

    // Constructor
    public ActionPanel(DrawingController drawing,
                       DrawingCanvas canvas,
                       LogPanel log, InfoPanel info) {

        this.drawing = drawing;
        this.canvas = canvas;
        this.log = log;
        this.info = info;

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

        //tombol select
        selectButton.setOnAction(e -> {
            if (drawing.getKomponenTerpilih() != null) {
                drawing.batalPilihKomponen();
                canvas.renderKomponen();
                info.updateInfo(null);
                log.tambahLog("Pilihan komponen dibatalkan.");
            } else {
                tampilkanFormSelect();
            }
        });

        //tombol move
        moveButton.setOnAction(e -> {

            if (drawing.getKomponenTerpilih() == null) {
                log.tambahLog("Pilih komponen terlebih dahulu.");
                return;
            }

            tampilkanFormMove();
        });

        deleteButton.setOnAction(e -> {

            Komponen komponen = drawing.getKomponenTerpilih();

            if (komponen == null) {
                log.tambahLog("Pilih komponen terlebih dahulu.");
                return;
            }
            else if (drawing.ruangMemilikiKomponen(komponen)) {
                log.tambahLog(
                        "Ruang tidak dapat dihapus karena masih memiliki Pintu/Jendela."
                );
                return;
            }
            else if (drawing.hapusKomponen(komponen)) {

                canvas.renderKomponen();
                info.updateInfo(null);

                log.tambahLog("Komponen berhasil dihapus.");

                tampilkanMenuUtama();

            }
            else {
                log.tambahLog("Komponen gagal dihapus.");
            }
        });

    }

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
        ComboBox<String> orientasiInput;

        if (menggunakanOrientasi) {

            orientasiInput = new ComboBox<>();

            orientasiInput.getItems().addAll(
                    "Horizontal",
                    "Vertikal"
            );

            orientasiInput.setPromptText("Orientasi");

            Label rekomendasiLabel = new Label(
                    "Pilih orientasi untuk melihat rekomendasi posisi."
            );
            rekomendasiLabel.setWrapText(true);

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

            inputGrid.add(
                    rekomendasiLabel,
                    0,
                    barisOrientasi + 1,
                    2,
                    1
            );

            orientasiInput.setOnAction(e -> {

                String orientasi = orientasiInput.getValue();
                StringBuilder rekomendasi = new StringBuilder();

                for (Komponen komponen : drawing.getDaftarKomponen()) {

                    if (!(komponen instanceof Ruang)) {
                        continue;
                    }

                    Ruang ruang = (Ruang) komponen;

                    double x = ruang.getPosisiX();
                    double y = ruang.getPosisiY();
                    double lebarRuang = ruang.getLebar();
                    double tinggiRuang = ruang.getTinggi();

                    // Ukuran komponen berdasarkan orientasi
                    double lebarKomponen;
                    double tinggiKomponen;

                    if ("Pintu".equals(tipe)) {
                        Pintu pintu = new Pintu(orientasi);
                        lebarKomponen = pintu.getLebar();
                        tinggiKomponen = pintu.getTinggi();
                    }
                    else {
                        Jendela jendela = new Jendela(orientasi);
                        lebarKomponen = jendela.getLebar();
                        tinggiKomponen = jendela.getTinggi();
                    }

                    rekomendasi.append("Ruang:\n");

                    if (orientasi.equals("Horizontal")) {

                        double yAtas = y;
                        double yBawah = y + tinggiRuang - tinggiKomponen;

                        double xMinimal = x + 10;
                        double xMaksimal = x + lebarRuang - lebarKomponen - 10;

                        rekomendasi.append("Rentang X = ")
                                .append(xMinimal).append(" sampai ")
                                .append(xMaksimal).append("\n\n");

                        rekomendasi.append("Y = ")
                                .append(yAtas).append(" atau ")
                                .append(yBawah).append("\n");



                    }
                    else {

                        double xKiri = x;
                        double xKanan = x + lebarRuang - lebarKomponen;

                        double yMinimal = y + 10;
                        double yMaksimal = y + tinggiRuang - tinggiKomponen - 10;

                        rekomendasi.append("X = ")
                                .append(xKiri).append(" atau ")
                                .append(xKanan).append("\n");

                        rekomendasi.append("Rentang Y = ")
                                .append(yMinimal).append(" sampai ")
                                .append(yMaksimal).append("\n\n");
                    }
                }

                if (rekomendasi.length() == 0) {
                    rekomendasiLabel.setText(
                            "Belum ada Ruang untuk dipasangi komponen."
                    );
                }
                else {
                    rekomendasiLabel.setText(
                            "Rekomendasi posisi:\n" + rekomendasi
                    );
                }
            });
        } else {
            orientasiInput = null;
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

            double posisiX = Double.parseDouble(xInput.getText());
            double posisiY = Double.parseDouble(yInput.getText());

            posisiX = Math.round(posisiX / 10) * 10;
            posisiY = Math.round(posisiY / 10) * 10;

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
            komponen.setPosisi(posisiX, posisiY);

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

    //Buat Select
    private void tampilkanFormSelect() {

        getChildren().clear();

        Label judulLabel = new Label("Select Component");

        ComboBox<String> jenisInput = new ComboBox<>();

        jenisInput.getItems().addAll(
                "Ruang",
                "Pintu",
                "Jendela"
        );

        jenisInput.setPromptText("Jenis Komponen");

        ComboBox<Integer> nomorInput = new ComboBox<>();

        nomorInput.setPromptText("Nomor Komponen");

        jenisInput.setOnAction(e -> {
            nomorInput.getItems().clear();

            String jenis = jenisInput.getValue();
            int jumlah = 0;

            for (Komponen komponen : drawing.getDaftarKomponen()) {
                if (jenis.equals("Ruang") && komponen instanceof Ruang) jumlah++;
                else if (jenis.equals("Pintu") && komponen instanceof Pintu) jumlah++;
                else if (jenis.equals("Jendela") && komponen instanceof Jendela) jumlah++;
            }

            for (int i = 1; i <= jumlah; i++) {
                nomorInput.getItems().add(i);
            }
        });

        // Tombol Select dan Cancel
        Button pilihButton = new Button("Select");
        Button cancelButton = new Button("Cancel");

        HBox buttonPanel = new HBox(10);

        pilihButton.setOnAction(e -> {
            if (jenisInput.getValue() == null || nomorInput.getValue() == null) {
                log.tambahLog("Jenis atau nomor belum dipilih.");
                return;
            }

            Komponen komponen = ambilKomponenBerdasarkanNomor(
                    jenisInput.getValue(),
                    nomorInput.getValue()
            );

            if (drawing.pilihKomponen(komponen)) {
                canvas.renderKomponen();
                info.updateInfo(komponen);
                log.tambahLog("Komponen berhasil dipilih.");
                tampilkanMenuUtama();
            } else {
                log.tambahLog("Komponen gagal dipilih.");
            }
        });

// Event tombol Cancel
        cancelButton.setOnAction(e -> {
            tampilkanMenuUtama();
        });

        buttonPanel.getChildren().addAll(
                pilihButton,
                cancelButton
        );

        getChildren().addAll(
                judulLabel,
                jenisInput,
                nomorInput,
                buttonPanel
        );
    }

    // Method lanjutan Select
    private Komponen ambilKomponenBerdasarkanNomor(
            String jenis, int nomor) {

        int hitungan = 0;

        for (Komponen komponen : drawing.getDaftarKomponen()) {

            boolean sesuai = false;

            if (jenis.equals("Ruang") && komponen instanceof Ruang) {
                sesuai = true;
            }
            else if (jenis.equals("Pintu") && komponen instanceof Pintu) {
                sesuai = true;
            }
            else if (jenis.equals("Jendela") && komponen instanceof Jendela) {
                sesuai = true;
            }

            if (sesuai) {

                hitungan++;

                if (hitungan == nomor) {
                    return komponen;
                }
            }
        }

        return null;
    }

    //Buat Formnya Move
    private void tampilkanFormMove() {

        getChildren().clear();

        Label judulLabel = new Label("Move Component");

        TextField xInput = new TextField();
        TextField yInput = new TextField();

        xInput.setPromptText("Posisi X Baru");
        yInput.setPromptText("Posisi Y Baru");

        Komponen komponenTerpilih = drawing.getKomponenTerpilih();

        Label rekomendasiLabel = new Label();
        rekomendasiLabel.setWrapText(true);

        if (komponenTerpilih instanceof Pintu
                || komponenTerpilih instanceof Jendela) {

            String orientasi;

            if (komponenTerpilih instanceof Pintu) {
                orientasi = ((Pintu) komponenTerpilih).getOrientasi();
            }
            else {
                orientasi = ((Jendela) komponenTerpilih).getOrientasi();
            }

            StringBuilder rekomendasi = new StringBuilder();

            for (Komponen item : drawing.getDaftarKomponen()) {

                if (!(item instanceof Ruang)) {
                    continue;
                }

                Ruang ruang = (Ruang) item;

                double x = ruang.getPosisiX();
                double y = ruang.getPosisiY();

                double lebarKomponen = komponenTerpilih.getLebar();
                double tinggiKomponen = komponenTerpilih.getTinggi();

                rekomendasi.append("Ruang:\n");

                if (orientasi.equalsIgnoreCase("Horizontal")) {

                    rekomendasi.append("Y = ")
                            .append(y).append(" atau ")
                            .append(y + ruang.getTinggi() - tinggiKomponen)
                            .append("\n");

                    rekomendasi.append("Rentang X = ")
                            .append(x + 10).append(" sampai ")
                            .append(x + ruang.getLebar() - lebarKomponen - 10)
                            .append("\n\n");

                }
                else {

                    rekomendasi.append("X = ")
                            .append(x).append(" atau ")
                            .append(x + ruang.getLebar() - lebarKomponen)
                            .append("\n");

                    rekomendasi.append("Rentang Y = ")
                            .append(y + 10).append(" sampai ")
                            .append(y + ruang.getTinggi() - tinggiKomponen - 10)
                            .append("\n\n");
                }
            }

            rekomendasiLabel.setText(
                    rekomendasi.length() == 0
                            ? "Belum ada Ruang."
                            : "Rekomendasi posisi:\n" + rekomendasi
            );
        }
        else {
            rekomendasiLabel.setText(
                    "Masukkan posisi baru untuk memindahkan Ruang."
            );
        }

        Button moveButton = new Button("Move");
        Button cancelButton = new Button("Cancel");

        HBox buttonPanel = new HBox(10);
        buttonPanel.getChildren().addAll(
                moveButton,
                cancelButton
        );

        getChildren().addAll(
                judulLabel,
                xInput,
                yInput,
                rekomendasiLabel,
                buttonPanel
        );

        // Event Move
        moveButton.setOnAction(e -> {

            if (!angkaValid(xInput.getText())
                    || !angkaValid(yInput.getText())) {

                log.tambahLog("Input posisi tidak valid.");
                return;
            }

            double posisiX = Double.parseDouble(xInput.getText());
            double posisiY = Double.parseDouble(yInput.getText());

            posisiX = Math.round(posisiX / 10) * 10;
            posisiY = Math.round(posisiY / 10) * 10;

            Komponen komponen = drawing.getKomponenTerpilih();
            if (drawing.ruangMemilikiKomponen(komponen)) {
                log.tambahLog("Ruang tidak dapat dipindahkan karena masih memiliki Pintu/Jendela.");
                return;
            }
            else if (drawing.pindahKomponen(
                    komponen,
                    posisiX,
                    posisiY)) {

                canvas.renderKomponen();
                info.updateInfo(komponen);

                log.tambahLog("Komponen berhasil dipindahkan.");

                tampilkanMenuUtama();

            } else {

                log.tambahLog("Komponen gagal dipindahkan.");
            }
        });

        // Event Cancel
        cancelButton.setOnAction(e -> {
            tampilkanMenuUtama();
        });
    }
}