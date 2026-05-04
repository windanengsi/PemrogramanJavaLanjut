package com.example.quiz.models;

public class Mahasiswa {
    private String nim;
    private String nama;

    // constructor kosong (WAJIB buat Spring)
    public Mahasiswa() {
    }

    // constructor isi
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    // getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    // setter
    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // optional biar output rapi
    @Override
    public String toString() {
        return "Mahasiswa{" +
                "nim='" + nim + '\'' +
                ", nama='" + nama + '\'' +
                '}';
    }
}