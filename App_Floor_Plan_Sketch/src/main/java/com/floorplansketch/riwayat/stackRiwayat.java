
package com.floorplansketch.riwayat;

import java.util.Stack;

// Mengelola riwayat Undo dan Redo.
public class stackRiwayat {

    public Stack<Action> undoStack;
    public Stack<Action> redoStack;

    public stackRiwayat() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Mencatat tindakan baru dan menghapus riwayat Redo.
    public void tambahRiwayat(Action action) {
        undoStack.push(action);
        redoStack.clear();
    }

    // Membatalkan tindakan terakhir.
    public boolean undo() {
        if (undoStack.empty()) {
            return false;
        }

        Action action = undoStack.pop();

        if (action.undo()) {
            redoStack.push(action);
            return true;
        }

        // Mengembalikan tindakan jika Undo gagal.
        undoStack.push(action);
        return false;
    }

    // Mengulangi tindakan yang sebelumnya dibatalkan.
    public boolean redo() {
        if (redoStack.empty()) {
            return false;
        }

        Action action = redoStack.pop();

        if (action.redo()) {
            undoStack.push(action);
            return true;
        }

        // Mengembalikan tindakan jika Redo gagal.
        redoStack.push(action);
        return false;
    }

    public boolean bisaUndo() {
        return !undoStack.empty();
    }

    public boolean bisaRedo() {
        return !redoStack.empty();
    }
}
