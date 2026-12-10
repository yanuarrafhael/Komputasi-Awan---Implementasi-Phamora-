
package com.example.pharmora.controller;

import com.example.pharmora.service.LaporanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/laporan")
public class LaporanController {

    private final LaporanService service;

    public LaporanController(LaporanService service) {
        this.service = service;
    }

    // Mengambil ringkasan laporan
    @GetMapping("/ringkasan")
    public Map<String, Object> ringkasan() {
        return service.ringkasan();
    }

    // Mengambil daftar stok obat
    @GetMapping("/stok")
    public List<Map<String, Object>> daftarStok() {
        return service.daftarStok();
    }

    // Mengambil daftar kategori obat
    @GetMapping("/kategori")
    public List<Map<String, Object>> daftarKategori() {
        return service.daftarKategori();
    }
}
