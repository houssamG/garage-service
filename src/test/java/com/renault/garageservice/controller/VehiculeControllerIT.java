package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.entity.Vehicule;
import com.renault.garageservice.repository.GarageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class VehiculeControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private GarageRepository garageRepository;

    @Test
    void testAjouterVehicule() {
        Garage g = new Garage();
        g.setNom("Garage Vehicule");
        g.setAdresse("Adresse V");
        garageRepository.save(g);

        Vehicule v = new Vehicule();
        v.setMarque("Renault");
        v.setNomModele("Clio");
        v.setGarage(g);

        Vehicule created = restTemplate.postForObject("/api/vehicules", v, Vehicule.class);
        assertNotNull(created.getId());

        ResponseEntity<Vehicule[]> response = restTemplate.getForEntity("/api/vehicules/modele/Clio", Vehicule[].class);
        assertTrue(response.getBody().length > 0);
    }
}
