package com.renault.garageservice.service;

import com.renault.garageservice.entity.Garage;
import com.renault.garageservice.repository.GarageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GarageServiceTest {

    @Mock
    private GarageRepository garageRepository;

    @InjectMocks
    private GarageService garageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreerGarage() {
        Garage g = new Garage();
        g.setNom("Garage A");

        when(garageRepository.save(any(Garage.class))).thenReturn(g);

        Garage resultat = garageService.creerGarage(g);
        assertEquals("Garage A", resultat.getNom());
        verify(garageRepository, times(1)).save(g);
    }

    @Test
    void testRecupererGarage_NotFound() {
        when(garageRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> garageService.recupererGarage(1L));
    }
}
