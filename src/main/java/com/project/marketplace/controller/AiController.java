package com.project.marketplace.controller;

import com.project.marketplace.dto.CerereDescriere;
import com.project.marketplace.service.AiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/genereaza-descriere")
    public Map<String, String> genereazaDescriere(@RequestBody CerereDescriere cerere) {
        String descriere = aiService.genereazaDescriere(cerere);
        return Map.of("descriere", descriere);
    }
}
