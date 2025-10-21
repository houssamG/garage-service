package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.service.GarageService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/garages")
public class GarageController {
    private GarageService garageService;

    public GarageController(GarageService garageService) {
        this.garageService = garageService;
    }

    @PostMapping public Garage creer(@RequestBody Garage g){ return garageService.creerGarage(g); }
    @PutMapping public Garage modifier(@RequestBody Garage g){ return garageService.modifierGarage(g); }
    @DeleteMapping("/{id}") public void supprimer(@PathVariable Long id){ garageService.supprimerGarage(id); }
    @GetMapping("/{id}") public Garage recuperer(@PathVariable Long id){ return garageService.recupererGarage(id); }
    @GetMapping
    public List<Garage> lister(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nom") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return garageService.listerGarages(pageable);
    }

    @GetMapping("/recherche/type-vehicule")
    public List<Garage> rechercherParType(@RequestParam String typeCarburant) {
        return garageService.rechercherParTypeVehicule(typeCarburant);
    }

    @GetMapping("/recherche/accessoire")
    public List<Garage> rechercherParAccessoire(@RequestParam String nomAccessoire) {
        return garageService.rechercherParAccessoire(nomAccessoire);
    }
}
