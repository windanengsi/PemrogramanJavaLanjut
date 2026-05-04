package com.example.quiz.controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.models.Mahasiswa;
import com.example.quiz.services.MahasiswaService;

@RestController
@RequestMapping("mahasiswa")
public class MahasiswaController {
  private final MahasiswaService mahasiswaService;

  public MahasiswaController(MahasiswaService mahasiswaService) {
    this.mahasiswaService = mahasiswaService;
  }

  //1. Tampilkan semua data mahasiswa
  @GetMapping()
  public String index () {
    return this.mahasiswaService.getAllMahasiswa();
  }

  // 2. Tampilkan data mahasiswa berdasarkan nim
  @GetMapping("/{nim}")
  public Mahasiswa getByNim(@PathVariable String nim){
    return mahasiswaService.getMahasiswaByNim(nim);
  }

  // 3. Tambah data mahasiswa
  @PostMapping()
  public Mahasiswa add(@RequestBody Mahasiswa mahasiswa){
    return mahasiswaService.addMahasiswa(mahasiswa);
  }

  // 4. Update data mahasiswa
  @PutMapping("/{nim}")
  public Mahasiswa update(@PathVariable String nim, @RequestBody Mahasiswa mahasiswa){
    return mahasiswaService.updateMahasiswa(nim, mahasiswa);
  }

  // 5. Hapus data Mahasiswa
  @DeleteMapping("/{nim}")
  public String delete(@PathVariable String nim){
    return mahasiswaService.deleteMahasiswa(nim);
  }

}