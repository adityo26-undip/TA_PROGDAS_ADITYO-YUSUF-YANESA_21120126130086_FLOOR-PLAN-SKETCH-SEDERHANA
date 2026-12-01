package com.floorplansketch.riwayat;

import com.floorplansketch.handler.DrawingController;
import com.floorplansketch.model.Komponen;

// Mencatat tindakan penghapusan komponen.
public class Delete extends Action {

    public DrawingController drawing;
    public Komponen komponen;

    public Delete(DrawingController drawing, Komponen komponen) {
        this.drawing = drawing;
        this.komponen = komponen;
    }

    // Undo mengembalikan komponen.
    @Override
    public boolean undo() {
        return drawing.tambahKomponenTanpaRiwayat(komponen);
    }

    // Redo menghapus kembali komponen.
    @Override
    public boolean redo() {
        return drawing.hapusKomponenTanpaRiwayat(komponen);
    }
}