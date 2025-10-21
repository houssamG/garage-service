package com.renault.garageservice.service;

import com.renault.garageservice.entity.Vehicule;
import com.renault.garageservice.repository.VehiculeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehiculeService {
    private  VehiculeRepository vehiculeRepository;
    private  KafkaTemplate<String,String> kafkaTemplate;

    public VehiculeService(VehiculeRepository vehiculeRepository, KafkaTemplate<String, String> kafkaTemplate) {
        this.vehiculeRepository = vehiculeRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    private static final int MAX_VEHICULES = 50;

    public Vehicule ajouterVehicule(Vehicule vehicule) {
        if(vehicule.getGarage().getVehicules().size() >= MAX_VEHICULES)
            throw new RuntimeException("Quota de 50 véhicules atteint pour ce garage");
        Vehicule saved = vehiculeRepository.save(vehicule);
        kafkaTemplate.send("vehicule-topic", "VehiculeCree:" + saved.getId());
        return saved;
    }

    public List<Vehicule> listerParGarage(Long garageId) { return vehiculeRepository.findByGarageId(garageId); }
    public List<Vehicule> listerParModele(String nomModele) { return vehiculeRepository.findByNomModele(nomModele); }
}
