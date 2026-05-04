package com.tiket.model;

public class Kereta {
    private String nama;
    private String rute;
    private double harga;

    public Kereta(String nama, String rute, double harga) {

        // VALIDASI: harga tidak boleh negatif
        if (harga < 0) {
            // THROW = melempar error jika kondisi tidak valid
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }

        this.nama = nama;
        this.rute = rute;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public String getRute() {
        return rute;
    }

    public double getHarga() {
        return harga;
    }
}