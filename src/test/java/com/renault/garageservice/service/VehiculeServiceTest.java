package com.renault.garageservice.service;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.entity.Vehicule;
import com.renault.garageservice.repository.VehiculeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VehiculeServiceTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @InjectMocks
    private VehiculeService vehiculeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAjouterVehicule_quotaRespecte() {
        Garage g = new Garage();
        g.setVehicules(new ArrayList<>());

        Vehicule v = new Vehicule();
        v.setGarage(g);

        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule resultat = vehiculeService.ajouterVehicule(v);
        assertEquals(v, resultat);
        verify(kafkaTemplate, times(1)).send(anyString(), anyString());
    }

    @Test
    void testAjouterVehicule_quotaDepasse() {
        Garage g = new Garage();
        ArrayList<Vehicule> liste = new ArrayList<>();
        for(int i=0;i<50;i++) liste.add(new Vehicule());
        g.setVehicules(liste);

        Vehicule v = new Vehicule();
        v.setGarage(g);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> vehiculeService.ajouterVehicule(v));
        assertEquals("Quota de 50 véhicules atteint pour ce garage", exception.getMessage());
    }
}
