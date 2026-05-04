package com.tiket.model;

public abstract class Tiket {
    private String nama;
    private String tujuan;
    protected double harga;

    public Tiket(String nama, String tujuan, double harga) {
        this.nama = nama;
        this.tujuan = tujuan;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public String getTujuan() {
        return tujuan;
    }

    public abstract double hitungHarga();
}