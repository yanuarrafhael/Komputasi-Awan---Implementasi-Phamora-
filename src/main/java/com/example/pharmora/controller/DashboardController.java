
package com.example.pharmora.controller;

import com.example.pharmora.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/ringkasan")
    public Map<String, Object> ringkasan() {
        return service.ringkasan();
    }

    @GetMapping("/obat")
    public List<Map<String, Object>> daftarObat() {
        return service.daftarObat();
    }
}
