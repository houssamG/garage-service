package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Accessoire;
import com.renault.garageservice.service.AccessoireService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accessoires")
public class AccessoireController {
    private final AccessoireService accessoireService;

    public AccessoireController(AccessoireService accessoireService) {
        this.accessoireService = accessoireService;
    }

    @PostMapping public Accessoire ajouter(@RequestBody Accessoire a){ return accessoireService.ajouterAccessoire(a); }
    @PutMapping public Accessoire modifier(@RequestBody Accessoire a){ return accessoireService.modifierAccessoire(a); }
    @DeleteMapping("/{id}") public void supprimer(@PathVariable Long id){ accessoireService.supprimerAccessoire(id); }
    @GetMapping("/vehicule/{vehiculeId}") public List<Accessoire> listerParVehicule(@PathVariable Long vehiculeId){ return accessoireService.listerParVehicule(vehiculeId); }
}
