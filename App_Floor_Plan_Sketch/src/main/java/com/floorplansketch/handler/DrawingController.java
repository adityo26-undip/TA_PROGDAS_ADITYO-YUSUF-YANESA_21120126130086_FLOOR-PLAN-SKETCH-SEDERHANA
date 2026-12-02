package com.floorplansketch.handler;

import com.floorplansketch.model.Komponen;
import com.floorplansketch.model.Ruang;
import com.floorplansketch.model.Pintu;
import com.floorplansketch.model.Jendela;

import com.floorplansketch.riwayat.*;

import java.util.ArrayList;

public class DrawingController {

    // Menyimpan seluruh komponen dalam drawing.
    private ArrayList<Komponen> daftarKomponen;

    // Menyimpan komponen yang sedang dipilih.
    private Komponen komponenTerpilih;

    // Mengelola riwayat Undo dan Redo.
    private stackRiwayat riwayat;


    // Constructor.
    public DrawingController() {
        daftarKomponen = new ArrayList<>();
        komponenTerpilih = null;
        riwayat = new stackRiwayat();
    }


    // Menambahkan komponen dan mencatat tindakannya.
    public boolean tambahKomponen(Komponen komponen) {

        if (!tambahKomponenTanpaRiwayat(komponen)) {
            return false;
        }

        riwayat.tambahRiwayat(new Add(this, komponen));
        return true;
    }


    // Menambahkan komponen tanpa mencatat riwayat.
    // Digunakan oleh proses Undo dan Redo.
    public boolean tambahKomponenTanpaRiwayat(Komponen komponen) {

        if (komponen == null || daftarKomponen.contains(komponen)) {
            return false;
        }

        // Memeriksa posisi Pintu dan Jendela.
        if (!cekPosisiKomponen(komponen)) {
            return false;
        }

        for (Komponen komponenLain : daftarKomponen) {

            if (!perluDicekOverlap(komponen, komponenLain)) {
                continue;
            }

            if (cekOverlap(komponen, komponenLain)) {
                return false;
            }
        }

        daftarKomponen.add(komponen);
        return true;
    }

    // Menentukan pasangan komponen yang perlu diperiksa overlap.
    private boolean perluDicekOverlap(Komponen a, Komponen b) {

        boolean ruangDenganPintuJendela =
                (a instanceof Ruang && (b instanceof Pintu || b instanceof Jendela))
                        || (b instanceof Ruang && (a instanceof Pintu || a instanceof Jendela));

        return !ruangDenganPintuJendela;
    }


    // Memeriksa apakah dua komponen saling bertumpuk.
    private boolean cekOverlap(Komponen a, Komponen b) {

        double kiriA = a.getPosisiX();
        double kananA = kiriA + a.getLebar();
        double atasA = a.getPosisiY();
        double bawahA = atasA + a.getTinggi();

        double kiriB = b.getPosisiX();
        double kananB = kiriB + b.getLebar();
        double atasB = b.getPosisiY();
        double bawahB = atasB + b.getTinggi();

        // Tepi yang bersentuhan tidak dihitung sebagai overlap.
        return kiriA < kananB
                && kananA > kiriB
                && atasA < bawahB
                && bawahA > atasB;
    }


    // Memilih komponen yang sudah terdaftar.
    public boolean pilihKomponen(Komponen komponen) {

        if (komponen == null || !daftarKomponen.contains(komponen)) {
            return false;
        }

        komponenTerpilih = komponen;
        return true;
    }


    // Mengambil komponen yang sedang dipilih.
    public Komponen getKomponenTerpilih() {
        return komponenTerpilih;
    }


    // Memindahkan komponen dan mencatat perubahan posisinya.
    public boolean pindahKomponen(Komponen komponen,
                                  double posisiX, double posisiY) {

        if (komponen == null || !daftarKomponen.contains(komponen)) {
            return false;
        }
        // Ruang tidak boleh dipindahkan jika memiliki Pintu/Jendela
        else if (komponen instanceof Ruang) {

            for (Komponen komponenLain : daftarKomponen) {

                if (komponenLain instanceof Pintu
                        || komponenLain instanceof Jendela) {

                    if (cekPosisiTepi(komponenLain, (Ruang) komponen)) {
                        return false;
                    }
                }
            }
        }

        // Menyimpan posisi sebelum dipindahkan.
        double posisiLamaX = komponen.getPosisiX();
        double posisiLamaY = komponen.getPosisiY();

        if (!pindahKomponenTanpaRiwayat(komponen, posisiX, posisiY)) {
            return false;
        }

        // Mencatat posisi lama dan posisi baru.
        riwayat.tambahRiwayat(new Move(
                this, komponen,
                posisiLamaX, posisiLamaY,
                posisiX, posisiY
        ));

        return true;
    }


    // Memindahkan komponen tanpa mencatat riwayat.
    // Digunakan oleh proses Undo dan Redo.
    public boolean pindahKomponenTanpaRiwayat(
            Komponen komponen, double posisiX, double posisiY) {

        if (komponen == null || !daftarKomponen.contains(komponen)) {
            return false;
        }

        double posisiLamaX = komponen.getPosisiX();
        double posisiLamaY = komponen.getPosisiY();

        komponen.setPosisi(posisiX, posisiY);

        // Memeriksa posisi Pintu dan Jendela.
        if (!cekPosisiKomponen(komponen)) {
            komponen.setPosisi(posisiLamaX, posisiLamaY);
            return false;
        }

        for (Komponen komponenLain : daftarKomponen) {

            if (komponen == komponenLain) {
                continue;
            }

            if (!perluDicekOverlap(komponen, komponenLain)) {
                continue;
            }

            if (cekOverlap(komponen, komponenLain)) {
                komponen.setPosisi(posisiLamaX, posisiLamaY);
                return false;
            }
        }

        return true;
    }

    // Menghapus komponen dan mencatat tindakannya.
    public boolean hapusKomponen(Komponen komponen) {

        if (!hapusKomponenTanpaRiwayat(komponen)) {
            return false;
        }

        riwayat.tambahRiwayat(new Delete(this, komponen));
        return true;
    }


    // Menghapus komponen tanpa mencatat riwayat.
    // Digunakan oleh proses Undo dan Redo.
    public boolean hapusKomponenTanpaRiwayat(Komponen komponen) {

        if (komponen == null || !daftarKomponen.remove(komponen)) {
            return false;
        }

        if (komponenTerpilih == komponen) {
            komponenTerpilih = null;
        }

        return true;
    }


    // Mengambil salinan daftar komponen.
    public ArrayList<Komponen> getDaftarKomponen() {
        return new ArrayList<>(daftarKomponen);
    }


    // Menjalankan Undo dan Redo.
    public boolean undo() {
        return riwayat.undo();
    }

    public boolean redo() {
        return riwayat.redo();
    }


    // Memeriksa ketersediaan Undo dan Redo.
    public boolean bisaUndo() {
        return riwayat.bisaUndo();
    }

    public boolean bisaRedo() {
        return riwayat.bisaRedo();
    }
    // Memeriksa apakah Pintu/Jendela berada pada tepat satu Ruang.
    private boolean cekPosisiKomponen(Komponen komponen) {

        if (!(komponen instanceof Pintu)
                && !(komponen instanceof Jendela)) {
            return true;
        }

        int jumlahRuang = 0;

        for (Komponen komponenLain : daftarKomponen) {

            if (komponenLain instanceof Ruang) {

                if (cekPosisiTepi(komponen, (Ruang) komponenLain)) {
                    jumlahRuang++;
                }
            }
        }

        return jumlahRuang == 1;
    }


    // Memeriksa apakah komponen menempel pada sisi Ruang.
    private boolean cekPosisiTepi(
            Komponen komponen, Ruang ruang) {

        double x = komponen.getPosisiX();
        double y = komponen.getPosisiY();

        double lebar = komponen.getLebar();
        double tinggi = komponen.getTinggi();

        double kiri = ruang.getPosisiX();
        double kanan = kiri + ruang.getLebar();

        double atas = ruang.getPosisiY();
        double bawah = atas + ruang.getTinggi();

        String orientasi;

        if (komponen instanceof Pintu) {
            orientasi = ((Pintu) komponen).getOrientasi();
        } else {
            orientasi = ((Jendela) komponen).getOrientasi();
        }

        double toleransi = 0.0001;

        boolean horizontal =
                "horizontal".equalsIgnoreCase(orientasi)
                        && (Math.abs(y - atas) < toleransi
                        || Math.abs(y + tinggi - bawah) < toleransi)
                        && x > kiri
                        && x + lebar < kanan;

        boolean vertikal =
                "vertikal".equalsIgnoreCase(orientasi)
                        && (Math.abs(x - kiri) < toleransi
                        || Math.abs(x + lebar - kanan) < toleransi)
                        && y > atas
                        && y + tinggi < bawah;

        return horizontal || vertikal;
    }

    // Membatalkan komponen yang sedang dipilih.
    public void batalPilihKomponen() {
        komponenTerpilih = null;
    }

    // Cek punya komponen buat log
    public boolean ruangMemilikiKomponen(Komponen komponen) {

        if (!(komponen instanceof Ruang)) {
            return false;
        }

        for (Komponen komponenLain : daftarKomponen) {

            if (komponenLain instanceof Pintu
                    || komponenLain instanceof Jendela) {

                if (cekPosisiTepi(komponenLain, (Ruang) komponen)) {
                    return true;
                }
            }
        }

        return false;
    }
}

