package com.floorplansketch.model;

public class Ruang extends Komponen {

    public Ruang(double lebar, double tinggi) {
        super(lebar, tinggi);
    }

    @Override
    public String infoKomponen() {
        return "Ruang dengan lebar " + getLebar()
                + " dan tinggi " + getTinggi();
    }
}