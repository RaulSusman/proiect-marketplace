package com.project.marketplace.controller;

import com.project.marketplace.model.Mesaj;
import com.project.marketplace.service.MesajService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/anunturi/{anuntId}/mesaje")
public class MesajController {
    private final MesajService mesajService;

    public MesajController(MesajService mesajService) {
        this.mesajService = mesajService;
    }

    @PostMapping
    public Mesaj trimiteMesaj(@PathVariable Long anuntId, @RequestBody Mesaj mesaj) {
        return mesajService.trimiteMesaj(anuntId, mesaj);
    }

    @GetMapping
    public List<Mesaj> obtineMesaj(@PathVariable Long anuntId) {
        return mesajService.obtineMesajePentruAnunt(anuntId);
    }
}
