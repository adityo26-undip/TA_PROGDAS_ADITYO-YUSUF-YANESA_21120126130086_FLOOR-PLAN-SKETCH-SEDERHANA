package com.floorplansketch.model;

public abstract class Komponen {

    // Atribut
    private double posisiX = 0;
    private double posisiY = 0;
    private double lebar;
    private double tinggi;

    // Constructor
    public Komponen(double lebar, double tinggi) {
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    // Getter
    public double getPosisiX() {
        return posisiX;
    }

    public double getPosisiY() {
        return posisiY;
    }

    public double getLebar() {
        return lebar;
    }

    public double getTinggi() {
        return tinggi;
    }

    // Mengubah posisi komponen
    public void setPosisi(double posisiX, double posisiY) {
        this.posisiX = posisiX;
        this.posisiY = posisiY;
    }

    // Method abstrak
    public abstract String infoKomponen();
}