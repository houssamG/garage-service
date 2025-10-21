package com.renault.garageservice.service;

import com.renault.garageservice.entity.Accessoire;
import com.renault.garageservice.repository.AccessoireRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccessoireServiceTest {

    @Mock
    private AccessoireRepository accessoireRepository;

    @InjectMocks
    private AccessoireService accessoireService;


    @Test
    void testAjouterAccessoire() {
        Accessoire a = Accessoire.builder().nom("GPS").build();

        when(accessoireRepository.save(a)).thenReturn(a);

        Accessoire resultat = accessoireService.ajouterAccessoire(a);
        assertEquals("GPS", resultat.getNom());
        verify(accessoireRepository, times(1)).save(a);
    }
}
