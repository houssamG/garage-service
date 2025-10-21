package com.renault.garageservice.controller;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.repository.GarageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GarageControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private GarageRepository garageRepository;

    @Test
    void testCreerEtRecupererGarage() {
        Garage g = new Garage();
        g.setNom("Garage Test");
        g.setAdresse("Rue Test");

        Garage created = restTemplate.postForObject("/api/garages", g, Garage.class);
        assertNotNull(created.getId());

        ResponseEntity<Garage> response = restTemplate.getForEntity("/api/garages/" + created.getId(), Garage.class);
        assertEquals("Garage Test", response.getBody().getNom());
    }
}
