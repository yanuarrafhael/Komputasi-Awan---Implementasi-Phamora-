
package com.example.pharmora.service;

import com.example.pharmora.repository.DashboardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final DashboardRepository repo;

    public DashboardService(DashboardRepository repo) {
        this.repo = repo;
    }

    public Map<String, Object> ringkasan() {
        return repo.ringkasan();
    }

    public List<Map<String, Object>> daftarObat() {
        return repo.daftarObat();
    }
}
