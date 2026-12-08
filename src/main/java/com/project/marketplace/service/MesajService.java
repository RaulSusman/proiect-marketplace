package com.project.marketplace.service;

import com.project.marketplace.model.Anunt;
import com.project.marketplace.model.Mesaj;
import com.project.marketplace.repository.AnuntRepository;
import com.project.marketplace.repository.MesajRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MesajService {
    private final MesajRepository mesajRepository;
    private final AnuntRepository anuntRepository;

    public MesajService(MesajRepository mesajRepository, AnuntRepository anuntRepository) {
        this.mesajRepository = mesajRepository;
        this.anuntRepository = anuntRepository;
    }

    public Mesaj trimiteMesaj(Long anuntId, Mesaj mesaj) {
        if (mesaj.getContinut() == null || mesaj.getContinut().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mesajul nu poate fi gol");
        if (mesaj.getExpeditor() == null || mesaj.getExpeditor().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expeditorul nu poate fi null");
        Anunt anunt = anuntRepository.findById(anuntId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nu exista id-ul"));
        mesaj.setAnunt(anunt);
        if (mesaj.getDestinatar() == null || mesaj.getDestinatar().isBlank()) mesaj.setDestinatar(anunt.getVanzator());
        mesaj.setDataTrimiterii(LocalDateTime.now());
        return mesajRepository.save(mesaj);
    }

    public List<Mesaj> obtineMesajePentruAnunt(Long anuntId) {
        return mesajRepository.findByAnuntIdOrderByDataTrimiteriiAsc(anuntId);
    }
}
