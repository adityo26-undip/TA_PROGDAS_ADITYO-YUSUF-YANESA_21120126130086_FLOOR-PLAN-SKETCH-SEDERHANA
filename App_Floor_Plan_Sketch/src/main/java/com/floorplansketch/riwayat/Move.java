package com.floorplansketch.riwayat;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.Komponen;

// Mencatat tindakan pemindahan komponen.
public class Move extends Action {

    public DrawingController drawing;
    public Komponen komponen;

    public double posisiLamaX, posisiLamaY;
    public double posisiBaruX, posisiBaruY;

    public Move(DrawingController drawing, Komponen komponen,
                double posisiLamaX, double posisiLamaY,
                double posisiBaruX, double posisiBaruY) {

        this.drawing = drawing;
        this.komponen = komponen;
        this.posisiLamaX = posisiLamaX;
        this.posisiLamaY = posisiLamaY;
        this.posisiBaruX = posisiBaruX;
        this.posisiBaruY = posisiBaruY;
    }

    // Undo mengembalikan posisi awal.
    @Override
    public boolean undo() {
        return drawing.pindahKomponenTanpaRiwayat(
                komponen, posisiLamaX, posisiLamaY
        );
    }

    // Redo menerapkan posisi baru.
    @Override
    public boolean redo() {
        return drawing.pindahKomponenTanpaRiwayat(
                komponen, posisiBaruX, posisiBaruY
        );
    }
    

}