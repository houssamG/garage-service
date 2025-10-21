package com.renault.garageservice.repository;

import com.renault.garageservice.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByGarageId(Long garageId);
    List<Vehicule> findByNomModele(String nomModele);
}
