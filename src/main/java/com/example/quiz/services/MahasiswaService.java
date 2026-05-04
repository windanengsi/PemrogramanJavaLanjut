package com.example.quiz.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.quiz.models.Mahasiswa;

@Service
public class MahasiswaService {

  public String getAllMahasiswa(){
    return mahasiswaMap.values().toString(); 
  }

  private final Map<String, Mahasiswa> mahasiswaMap = new HashMap<>();

  public MahasiswaService() {
    // Contoh data awal
    Mahasiswa mahasiswa1 = new Mahasiswa("123", "John Doe");
    Mahasiswa mahasiswa2 = new Mahasiswa("456", "Jane Doe");
    mahasiswaMap.put(mahasiswa1.getNim(), mahasiswa1);
    mahasiswaMap.put(mahasiswa2.getNim(), mahasiswa2);
  }

  // 2. Ambil berdasarkan nim mahasiswa
  public Mahasiswa getMahasiswaByNim(String nim){
    return mahasiswaMap.get(nim);
  }

  // 3. Tambah data mahasiswa
  public Mahasiswa addMahasiswa(Mahasiswa mahasiswa){
    mahasiswaMap.put(mahasiswa.getNim(), mahasiswa);
    return mahasiswa;
  }

  // 4. Update data mahasiswa
  public Mahasiswa updateMahasiswa(String nim, Mahasiswa mahasiswa){
    if(mahasiswaMap.containsKey(nim)){
      mahasiswaMap.put(nim, mahasiswa);
      return mahasiswa;
    }
    return null;
  }

  // 5. Hapus data mahasiswa
  public String deleteMahasiswa(String nim){
    mahasiswaMap.remove(nim);
    return "Data berhasil dihapus";
  }

}