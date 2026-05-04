package com.tiket;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tiket.model.Kereta;
import com.tiket.model.Tiket;
import com.tiket.model.TiketBisnis;
import com.tiket.model.TiketEkonomi;
import com.tiket.service.Pembayaran;
import com.tiket.service.PembayaranOnline;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            

        // DATA KERETA (DINAMIS)
        List<Kereta> daftarKereta = new ArrayList<>();

        daftarKereta.add(new Kereta("KA Siliwangi", "Cipatat - Sukabumi", 50000));
        daftarKereta.add(new Kereta("KA Parahyangan", "Bandung - Jakarta", 120000));
        daftarKereta.add(new Kereta("KA Lodaya", "Bandung - Solo", 200000));


        // TAMPILKAN DAFTAR KERETA

        System.out.println("=== DAFTAR KERETA ===");
        for (int i = 0; i < daftarKereta.size(); i++) {
            Kereta k = daftarKereta.get(i);
            System.out.println((i + 1) + ". " + k.getNama() +
                    " | " + k.getRute() +
                    " | Rp " + k.getHarga());
        }


        // INPUT USER

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        // Validasi Nama
        if (nama.isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong!");
        }

        System.out.print("Pilih nomor kereta: ");
        int pilih = input.nextInt();
        input.nextLine(); // biar aman

        Kereta keretaDipilih = daftarKereta.get(pilih - 1);

        System.out.print("Pilih kelas (1. Ekonomi / 2. Bisnis): ");
        int kelas = input.nextInt();


        
        // OBJECT TIKET (POLYMORPHISM)

        
        Tiket tiket;

        if (kelas == 1) {
            tiket = new TiketEkonomi(nama, keretaDipilih.getRute(), keretaDipilih.getHarga());
        } else {
            tiket = new TiketBisnis(nama, keretaDipilih.getRute(), keretaDipilih.getHarga());
        }

        // OUTPUT
        System.out.println("\n=== DETAIL TIKET ===");
        System.out.println("Nama: " + tiket.getNama());
        System.out.println("Rute: " + tiket.getTujuan());
        System.out.println("Harga: " + tiket.hitungHarga());

        // PEMBAYARAN
        Pembayaran bayar = new PembayaranOnline();
        bayar.prosesPembayaran(tiket.hitungHarga());

    } catch (Exception e) {
        System.out.println("Input tidak valid, silahkan input ulang! " + e.getMessage());
        } finally {
        input.close();

        }
    }
}