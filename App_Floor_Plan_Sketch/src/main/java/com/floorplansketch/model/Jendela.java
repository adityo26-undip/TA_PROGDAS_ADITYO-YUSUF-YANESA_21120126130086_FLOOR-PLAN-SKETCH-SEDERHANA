
package com.floorplansketch.model;

public class Jendela extends Komponen {

    private String orientasi;

    public Jendela(String orientasi) {

        super(
                orientasi.equalsIgnoreCase("horizontal") ? 20 : 10,
                orientasi.equalsIgnoreCase("horizontal") ? 10 : 20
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
        return "Jendela dengan orientasi " + orientasi;
    }
}
