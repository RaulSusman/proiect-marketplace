package com.project.marketplace.service;

import com.project.marketplace.model.Anunt;
import com.project.marketplace.repository.AnuntRepository;
import com.project.marketplace.repository.MesajRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AnuntService {
    private final AnuntRepository anuntRepository;
    private final MesajRepository mesajRepository;

    public AnuntService(AnuntRepository anuntRepository, MesajRepository mesajRepository) {
        this.anuntRepository = anuntRepository;
        this.mesajRepository = mesajRepository;
    }

    public Anunt publicaAnunt(Anunt anunt) {
        valideazaAnunt(anunt);
        return anuntRepository.save(anunt);
    }

    public List<Anunt> obtineToateAnunturile() {
        return anuntRepository.findAll();
    }

    @Transactional
    public void stergeAnunt(Long id) {
        if (!anuntRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Anunțul nu există");
        }
        mesajRepository.deleteByAnuntId(id);
        anuntRepository.deleteById(id);
    }

    public List<Anunt> cautaSiFiltreaza(String cautare, String categorie, Double pretMax) {
        List<Anunt> toate = anuntRepository.findAll();
        List<Anunt> rezultate = new ArrayList<>();
        for (Anunt a : toate) {
            if (cautare != null && (a.getTitlu() == null || !a.getTitlu().toLowerCase().contains(cautare.toLowerCase())))
                continue;
            if (categorie != null && (a.getCategorie() == null || !a.getCategorie().equalsIgnoreCase(categorie)))
                continue;
            if (pretMax != null && (a.getPret() == null || a.getPret() > pretMax)) continue;
            rezultate.add(a);
        }
        return rezultate;
    }

    private void valideazaAnunt(Anunt anunt) {
        if (anunt.getTitlu() == null || anunt.getTitlu().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Titlul este obligatoriu");
        }
        if (anunt.getPret() == null || anunt.getPret() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pretul trebuie sa fie mai mare decat 0");
        }
        if (anunt.getCategorie() == null || anunt.getCategorie().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria este obligatorie");
        }
        if (anunt.getOras() == null || anunt.getOras().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Orasul este obligatoriu");
        }
        if (anunt.getVanzator() == null || anunt.getVanzator().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Adaugă-ți numele de vânzător");
        }
        if (anunt.getDescriere() == null || anunt.getDescriere().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Descrierea este obligatorie");
        }
    }

    public Anunt actualizeazaAnunt(Long id, Anunt anuntNou) {
        valideazaAnunt(anuntNou);
        Anunt existent = anuntRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Anuntul nu a fost gasit"));
        existent.setTitlu(anuntNou.getTitlu());
        existent.setDescriere(anuntNou.getDescriere());
        existent.setCategorie(anuntNou.getCategorie());
        existent.setOras(anuntNou.getOras());
        existent.setVanzator(anuntNou.getVanzator());
        existent.setPret(anuntNou.getPret());
        return anuntRepository.save(existent);
    }
}
