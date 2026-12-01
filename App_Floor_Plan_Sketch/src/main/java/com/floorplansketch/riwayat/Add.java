package com.floorplansketch.riwayat;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.Komponen;

// Mencatat tindakan penambahan komponen.
public class Add extends Action {

    public DrawingController drawing;
    public Komponen komponen;

    public Add(DrawingController drawing, Komponen komponen) {
        this.drawing = drawing;
        this.komponen = komponen;
    }

    // Undo menghapus komponen.
    @Override
    public boolean undo() {
        return drawing.hapusKomponenTanpaRiwayat(komponen);
    }

    // Redo menambahkan kembali komponen.
    @Override
    public boolean redo() {
        return drawing.tambahKomponenTanpaRiwayat(komponen);
    }
}