package com.tiket.model;

public class TiketBisnis extends Tiket {

    public TiketBisnis(String nama, String tujuan, double harga) {
        super(nama, tujuan, harga);
    }

    @Override
    public double hitungHarga() {
        return harga + 50000;
    }
}