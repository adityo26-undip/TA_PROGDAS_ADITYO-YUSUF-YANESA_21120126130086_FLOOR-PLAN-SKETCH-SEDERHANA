
package com.floorplansketch.gui;

import com.floorplansketch.model.*;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class InfoPanel extends VBox {

    private Label tipeLabel;
    private Label posisiXLabel;
    private Label posisiYLabel;
    private Label lebarLabel;
    private Label tinggiLabel;
    private Label orientasiLabel;

    public InfoPanel() {

        Label judul = new Label("Component Information");

        tipeLabel = new Label("Type: No component");
        posisiXLabel = new Label("Position X: -");
        posisiYLabel = new Label("Position Y: -");
        lebarLabel = new Label("Lebar: -");
        tinggiLabel = new Label("Tinggi: -");
        orientasiLabel = new Label("Orientasi: -");

        GridPane infoGrid = new GridPane();

        infoGrid.setHgap(25);
        infoGrid.setVgap(8);

        infoGrid.add(tipeLabel, 0, 0);
        infoGrid.add(posisiXLabel, 1, 0);
        infoGrid.add(posisiYLabel, 2, 0);
        infoGrid.add(lebarLabel, 3, 0);
        infoGrid.add(tinggiLabel, 4, 0);
        infoGrid.add(orientasiLabel, 5, 0);

        getChildren().addAll(judul, infoGrid);

        setSpacing(10);
        setPadding(new Insets(10));
    }

    // Memperbarui informasi komponen.
    public void updateInfo(Komponen komponen) {

        if (komponen == null) {

            tipeLabel.setText("Type: No component");
            posisiXLabel.setText("Position X: -");
            posisiYLabel.setText("Position Y: -");
            lebarLabel.setText("Lebar: -");
            tinggiLabel.setText("Tinggi: -");
            orientasiLabel.setText("Orientasi: -");

            return;
        }

        tipeLabel.setText(
                "Type: " + komponen.getClass().getSimpleName()
        );

        posisiXLabel.setText(
                "Position X: " + komponen.getPosisiX()
        );

        posisiYLabel.setText(
                "Position Y: " + komponen.getPosisiY()
        );

        lebarLabel.setText(
                "Lebar: " + komponen.getLebar()
        );

        tinggiLabel.setText(
                "Tinggi: " + komponen.getTinggi()
        );

        if (komponen instanceof Pintu) {

            orientasiLabel.setText(
                    "Orientasi: " + ((Pintu) komponen).getOrientasi()
            );
        }
        else if (komponen instanceof Jendela) {

            orientasiLabel.setText(
                    "Orientasi: " + ((Jendela) komponen).getOrientasi()
            );
        }
        else {
            orientasiLabel.setText("Orientasi: -");
        }
    }
}
