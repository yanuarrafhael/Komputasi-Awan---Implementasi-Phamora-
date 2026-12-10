
package com.example.pharmora.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class DashboardRepository {

    private final JdbcTemplate jdbc;

    public DashboardRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Mengambil ringkasan data untuk kartu Dashboard
    public Map<String, Object> ringkasan() {
        return jdbc.queryForMap(
            "SELECT " +
            "COUNT(*) AS totalObat, " +
            "COALESCE(SUM(CASE WHEN Stok <= 30 THEN 1 ELSE 0 END), 0) AS stokMenipis, " +
            "COALESCE(SUM(CASE WHEN TanggalExpired >= CURDATE() " +
            "AND TanggalExpired <= DATE_ADD(CURDATE(), INTERVAL 90 DAY) " +
            "THEN 1 ELSE 0 END), 0) AS mauKedaluwarsa, " +
            "COALESCE(SUM(CASE WHEN TanggalExpired < CURDATE() " +
            "THEN 1 ELSE 0 END), 0) AS sudahKedaluwarsa " +
            "FROM obat"
        );
    }

    // Mengambil daftar obat untuk tabel Dashboard
    public List<Map<String, Object>> daftarObat() {
        return jdbc.queryForList(
            "SELECT " +
            "o.IdObat AS idObat, " +
            "o.NamaObat AS namaObat, " +
            "o.IdKategori AS idKategori, " +
            "COALESCE(k.NamaKategori, o.IdKategori) AS namaKategori, " +
            "o.Stok AS stok, " +
            "o.Deskripsi AS keterangan, " +
            "DATE_FORMAT(o.TanggalExpired, '%Y-%m-%d') AS tglExpired " +
            "FROM obat o " +
            "LEFT JOIN kategori k ON k.IdKategori = o.IdKategori " +
            "ORDER BY o.IdObat"
        );
    }
}
