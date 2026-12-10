
package com.example.pharmora.service;

import com.example.pharmora.repository.LaporanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class LaporanService {

    private final LaporanRepository repo;

    public LaporanService(LaporanRepository repo) {
        this.repo = repo;
    }

    // Mengambil ringkasan laporan
    public Map<String, Object> ringkasan() {
        return repo.ringkasan();
    }

    // Mengambil daftar stok obat
    public List<Map<String, Object>> daftarStok() {
        return repo.daftarStok();
    }

    // Mengambil daftar kategori obat
    public List<Map<String, Object>> daftarKategori() {
        return repo.daftarKategori();
    }
}
