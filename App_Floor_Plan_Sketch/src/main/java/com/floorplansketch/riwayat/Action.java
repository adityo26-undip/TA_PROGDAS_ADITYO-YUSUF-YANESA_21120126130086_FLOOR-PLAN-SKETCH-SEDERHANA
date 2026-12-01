package com.floorplansketch.riwayat;

// Dasar untuk tindakan yang mendukung Undo dan Redo.
public abstract class Action {

    public abstract boolean undo();

    public abstract boolean redo();
}