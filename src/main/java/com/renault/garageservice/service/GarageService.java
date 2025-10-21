package com.renault.garageservice.service;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.repository.GarageRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GarageService {
    private GarageRepository garageRepository;

    public GarageService(GarageRepository garageRepository) {
        this.garageRepository = garageRepository;
    }

    public Garage creerGarage(Garage garage) { return garageRepository.save(garage); }
    public Garage modifierGarage(Garage garage) { return garageRepository.save(garage); }
    public void supprimerGarage(Long id) { garageRepository.deleteById(id); }
    public Garage recupererGarage(Long id) { return garageRepository.findById(id).orElseThrow(); }
    public List<Garage> listerGarages(Pageable pageable) { return garageRepository.findAll(pageable).getContent(); }

    public List<Garage> rechercherParTypeVehicule(String typeCarburant) {
        return garageRepository.findGaragesByTypeVehicule(typeCarburant);
    }

    public List<Garage> rechercherParAccessoire(String nomAccessoire) {
        return garageRepository.findGaragesByAccessoire(nomAccessoire);
    }
}
