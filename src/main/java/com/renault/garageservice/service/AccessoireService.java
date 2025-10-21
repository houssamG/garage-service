package com.renault.garageservice.service;

import com.renault.garageservice.entity.Accessoire;
import com.renault.garageservice.repository.AccessoireRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccessoireService {
    private AccessoireRepository accessoireRepository;

    public AccessoireService(AccessoireRepository accessoireRepository) {
        this.accessoireRepository = accessoireRepository;
    }

    public Accessoire ajouterAccessoire(Accessoire a){ return accessoireRepository.save(a); }
    public Accessoire modifierAccessoire(Accessoire a){ return accessoireRepository.save(a); }
    public void supprimerAccessoire(Long id){ accessoireRepository.deleteById(id); }
    public List<Accessoire> listerParVehicule(Long vehiculeId){ return accessoireRepository.findByVehiculeId(vehiculeId); }
}
