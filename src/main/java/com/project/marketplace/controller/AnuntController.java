package com.project.marketplace.controller;

import com.project.marketplace.model.Anunt;
import com.project.marketplace.service.AnuntService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/anunturi")
public class AnuntController {
    private final AnuntService anuntService;

    public AnuntController(AnuntService anuntService) {
        this.anuntService = anuntService;
    }

    @PostMapping
    public Anunt publicaAnunt(@RequestBody Anunt anunt) {
        return anuntService.publicaAnunt(anunt);
    }

    @DeleteMapping("/{id}")
    public void stergeAnunt(@PathVariable Long id) {
        anuntService.stergeAnunt(id);
    }

    @GetMapping
    public List<Anunt> cautaSiFiltreaza(@RequestParam(required = false) String cautare, @RequestParam(required = false) String categorie, @RequestParam(required = false) Double pretMax){
        return anuntService.cautaSiFiltreaza(cautare,categorie,pretMax);
    }

    @PutMapping("/{id}")
    public Anunt actualizeazaAnunt(@PathVariable Long id, @RequestBody Anunt anuntNou){
        return anuntService.actualizeazaAnunt(id,anuntNou);
    }
}
