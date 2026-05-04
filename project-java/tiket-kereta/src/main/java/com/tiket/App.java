package com.tiket;

import com.tiket.model.Tiket;
import com.tiket.model.TiketBisnis;
import com.tiket.model.TiketEkonomi;
import com.tiket.service.Pembayaran;
import com.tiket.service.PembayaranOnline;

public class App {
    public static void main(String[] args) {

        Tiket t1 = new TiketEkonomi("Winda", "Bandung", 100000);
        Tiket t2 = new TiketBisnis("Fatmah", "Jakarta", 150000);

        // Tiket 1 (tampilan tiket ekonomi)
        System.out.println("=== Tiket Ekonomi ===");
        System.out.println("Nama: " + t1.getNama());
        System.out.println("Tujuan: " + t1.getTujuan());
        System.out.println("Harga: " + t1.hitungHarga());

        System.out.println();

        // Tiket 2 (tampilan tiket bisnis)
        System.out.println("=== Tiket Bisnis ===");
        System.out.println("Nama: " + t2.getNama());
        System.out.println("Tujuan: " + t2.getTujuan());
        System.out.println("Harga: " + t2.hitungHarga());

        System.out.println();

        // Hitung Total
        double total = t1.hitungHarga() + t2.hitungHarga();
        System.out.println("Total Bayar : " + total);

        System.out.println();

        //Proses pembayaran 
        Pembayaran bayar = new PembayaranOnline();
        bayar.prosesPembayaran(total);
    }
}