package com.floorplansketch.gui;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.Komponen;
import com.floorplansketch.model.Ruang;
import com.floorplansketch.model.Pintu;
import com.floorplansketch.model.Jendela;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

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

    // Menggambar seluruh komponen
    public void renderKomponen() {

        // Membersihkan Canvas
        clearCanvas();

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
        }
    }
}