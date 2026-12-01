
package com.floorplansketch.model;

public class Jendela extends Komponen {

    private String orientasi;

    public Jendela(double lebar, double tinggi, String orientasi) {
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
        return "Jendela dengan orientasi " + orientasi;
    }
}
