package com.project.marketplace.service;

import com.project.marketplace.dto.CerereDescriere;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
public class AiService {
    @Value("${gemini.api.key}")
    private String apiKey;
    private final RestClient restClient = RestClient.create();

    public String genereazaDescriere(CerereDescriere cerere) {
        if (cerere.getTitlu() == null || cerere.getTitlu().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Titlul este obligatoriu pentru generarea descrierii");
        if (cerere.getCategorie() == null || cerere.getCategorie().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria este obligatorie pentru generarea descrierii");
        if (cerere.getDetalii() == null || cerere.getDetalii().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Detalile sunt obligatorii pentru generarea descrierii");
        String prompt = "Scrie o scurtă descriere, atractivă, de 3-4 propoziții pentru un anunț de vânzare, fără simboluri markdown. Titlul produsului: " + cerere.getTitlu() + "; Categoria produsului: " + cerere.getCategorie() + "; Detaliile produsului: " + cerere.getDetalii() + ".";
        Map<String, Object> body = Map.of("contents", List.of(Map.of("parts", List.of(Map.of("text", prompt)))));
        try {
            Map<?, ?> response = restClient.post().uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.8-flash:generateContent").header("x-goog-api-key", apiKey).contentType(MediaType.APPLICATION_JSON).body(body).retrieve().body(Map.class);
            List<?> candidates = (List<?>) response.get("candidates");
            Map<?, ?> primulCandidat = (Map<?, ?>) candidates.get(0);
            Map<?, ?> content = (Map<?, ?>) primulCandidat.get("content");
            List<?> parts = (List<?>) content.get("parts");
            Map<?, ?> primaParte = (Map<?, ?>) parts.get(0);
            return (String) primaParte.get("text");
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Serviciul AI este temporar aglomerat. Incearca din nou în câteva secunde.");
        }
    }
}
