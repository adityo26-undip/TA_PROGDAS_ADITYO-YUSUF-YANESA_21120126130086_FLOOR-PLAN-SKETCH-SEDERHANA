package com.floorplansketch.model;

public class Pintu extends Komponen {

    private String orientasi;

    public Pintu(String orientasi) {

        super(
                orientasi.equalsIgnoreCase("horizontal") ? 40 : 10,
                orientasi.equalsIgnoreCase("horizontal") ? 10 : 40
        );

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
