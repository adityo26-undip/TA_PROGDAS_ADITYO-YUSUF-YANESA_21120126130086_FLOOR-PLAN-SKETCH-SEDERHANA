
package com.floorplansketch.gui;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.Komponen;
import com.floorplansketch.model.Ruang;
import com.floorplansketch.model.Pintu;
import com.floorplansketch.model.Jendela;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class DrawingCanvas extends StackPane {

    // Atribut
    private Canvas canvas;
    private GraphicsContext gc;
    private DrawingController drawing;

    // Constructor
    public DrawingCanvas(DrawingController drawing) {

        this.drawing = drawing;

        // Membuat Canvas
        canvas = new Canvas(400, 300);

        // Mengambil GraphicsContext
        gc = canvas.getGraphicsContext2D();

        // Memasukkan Canvas ke panel
        getChildren().add(canvas);

        // Mengatur ukuran panel
        setMinSize(400, 300);

        // Menggambar komponen
        renderKomponen();
    }

    // Getter Canvas
    public Canvas getCanvas() {
        return canvas;
    }

    // Getter GraphicsContext
    public GraphicsContext getGraphicsContext() {
        return gc;
    }

    // Membersihkan area gambar
    public void clearCanvas() {

        gc.clearRect(
                0, 0,
                canvas.getWidth(),
                canvas.getHeight()
        );

        gc.setFill(Color.WHITE);

        gc.fillRect(
                0, 0,
                canvas.getWidth(),
                canvas.getHeight()
        );
    }

    // Menggambar Grid
    public void renderGrid() {

        double jarakGrid = 20;
        double ukuranLebar = canvas.getWidth();
        double ukuranTinggi = canvas.getHeight();

        for (int i = 0; i <= ukuranLebar / jarakGrid; i++) {

            double posisiX = i * jarakGrid;

            if (i % 5 == 0) {
                gc.setStroke(Color.LIGHTGRAY);
                gc.setLineWidth(1);
            } else {
                gc.setStroke(Color.WHITESMOKE);
                gc.setLineWidth(0.5);
            }

            gc.strokeLine(
                    posisiX, 0,
                    posisiX, ukuranTinggi
            );
            gc.setFill(Color.DARKGRAY);
            gc.setFont(Font.font(10));

            gc.fillText(
                    String.valueOf((int) posisiX),
                    posisiX + 3,
                    12
            );
        }

        for (int i = 0; i <= ukuranTinggi / jarakGrid; i++) {

            double posisiY = i * jarakGrid;

            if (i % 5 == 0) {
                gc.setStroke(Color.LIGHTGRAY);
                gc.setLineWidth(1);
            } else {
                gc.setStroke(Color.WHITESMOKE);
                gc.setLineWidth(0.7);
            }

            gc.strokeLine(
                    0, posisiY,
                    ukuranLebar, posisiY
            );
            gc.setFill(Color.DARKGRAY);
            gc.setFont(Font.font(10));

            gc.fillText(
                    String.valueOf((int) posisiY),
                    0,
                    posisiY + 3
            );
        }

    }

    // Menggambar seluruh komponen
    public void renderKomponen() {
        // Menyimpan nomor setiap jenis komponen
        Map<String, Integer> nomorKomponen = new HashMap<>();

        // Membersihkan Canvas
        clearCanvas();

        // Menggambar Grid
        renderGrid();

        // Mengambil daftar komponen
        for (Komponen komponen : drawing.getDaftarKomponen()) {


            double x = komponen.getPosisiX();
            double y = komponen.getPosisiY();
            double lebar = komponen.getLebar();
            double tinggi = komponen.getTinggi();

            // Menggambar Ruang
            if (komponen instanceof Ruang) {

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(2);

                gc.strokeRect(x, y, lebar, tinggi);
            }

            // Menggambar Pintu
            else if (komponen instanceof Pintu) {

                gc.setFill(Color.SADDLEBROWN);

                gc.fillRect(x, y, lebar, tinggi);
            }

            // Menggambar Jendela
            else if (komponen instanceof Jendela) {

                gc.setFill(Color.LIGHTBLUE);

                gc.fillRect(x, y, lebar, tinggi);
            }
            // Buat Pengenal Komponen
            String jenis = "";

            if (komponen instanceof Ruang) {
                jenis = "Ruang";
            }
            else if (komponen instanceof Pintu) {
                jenis = "Pintu";
            }
            else if (komponen instanceof Jendela) {
                jenis = "Jendela";
            }

// Menghitung nomor berdasarkan jenis
            int nomor = nomorKomponen.getOrDefault(jenis, 0) + 1;

            nomorKomponen.put(jenis, nomor);

// Menggambar label
            renderLabel(komponen, nomor);

            // Highlight select
            // Menandai komponen yang sedang dipilih
            if (komponen == drawing.getKomponenTerpilih()) {

                gc.setStroke(Color.ORANGE);
                gc.setLineWidth(3);

                gc.strokeRect(
                        x - 3,
                        y - 3,
                        lebar + 6,
                        tinggi + 6
                );
            }
        }
    }
    // Menampilkan nama komponen pada Canvas
    private void renderLabel(Komponen komponen, int nomor) {

        String nama = "";

        if (komponen instanceof Ruang) {
            nama = "Ruang " + nomor;
        }
        else if (komponen instanceof Pintu) {
            nama = "Pintu " + nomor;
        }
        else if (komponen instanceof Jendela) {
            nama = "Jendela " + nomor;
        }

        double x = komponen.getPosisiX();
        double y = komponen.getPosisiY();

        // Mengatur posisi label
        double tengahX = x + komponen.getLebar() / 2;
        double tengahY = y + komponen.getTinggi() / 2;

        gc.setFill(Color.BLACK);
        gc.setFont(Font.font(10));

        // Label Pintu dan Jendela diletakkan di atas komponen
        if (komponen instanceof Pintu || komponen instanceof Jendela) {
            gc.fillText(nama, x, y - 5);
        }
        else {
            gc.fillText(nama, tengahX, tengahY);
        }
    }
}
