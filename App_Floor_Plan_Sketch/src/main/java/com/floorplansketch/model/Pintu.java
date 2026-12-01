package com.floorplansketch.model;

public class Pintu extends Komponen {

    private String orientasi;

    public Pintu(double lebar, double tinggi, String orientasi) {
        super(lebar, tinggi);
        this.orientasi = orientasi;
    }

    public String getOrientasi() {
        return orientasi;
    }

    public void setOrientasi(String orientasi) {
        this.orientasi = orientasi;
    }

    @Override
    public String infoKomponen() {
        return "Pintu dengan orientasi " + orientasi;
    }
}
