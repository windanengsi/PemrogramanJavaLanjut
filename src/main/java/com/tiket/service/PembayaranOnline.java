package com.tiket.service;

public class PembayaranOnline implements Pembayaran {

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Pembayaran berhasil: Rp " + jumlah);
    }
}