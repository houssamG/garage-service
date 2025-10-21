package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Accessoire;
import com.renault.garageservice.entity.Vehicule;
import com.renault.garageservice.repository.VehiculeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AccessoireControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Test
    void testAjouterAccessoire() {
        Vehicule v = new Vehicule();
        v.setMarque("Renault");
        v.setNomModele("Megane");
        vehiculeRepository.save(v);

        Accessoire a = new Accessoire();
        a.setNom("GPS");
        a.setVehicule(v);

        Accessoire created = restTemplate.postForObject("/api/accessoires", a, Accessoire.class);
        assertNotNull(created.getId());

        Accessoire[] accessoires = restTemplate.getForObject("/api/accessoires/vehicule/" + v.getId(), Accessoire[].class);
        assertEquals(1, accessoires.length);
        assertEquals("GPS", accessoires[0].getNom());
    }
}
