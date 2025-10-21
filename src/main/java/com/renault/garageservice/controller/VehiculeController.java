package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Vehicule;
import com.renault.garageservice.service.VehiculeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {
    private VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping public Vehicule ajouter(@RequestBody Vehicule v){ return vehiculeService.ajouterVehicule(v); }
    @GetMapping("/garage/{garageId}") public List<Vehicule> listerParGarage(@PathVariable Long garageId){ return vehiculeService.listerParGarage(garageId); }
    @GetMapping("/modele/{nomModele}") public List<Vehicule> listerParModele(@PathVariable String nomModele){ return vehiculeService.listerParModele(nomModele); }
}
