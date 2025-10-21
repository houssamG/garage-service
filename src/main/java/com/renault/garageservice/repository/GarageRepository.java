package com.renault.garageservice.repository;

import com.renault.garageservice.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GarageRepository extends JpaRepository<Garage, Long> {
    @Query("SELECT DISTINCT g FROM Garage g JOIN g.vehicules v WHERE v.typeCarburant = :typeCarburant")
    List<Garage> findGaragesByTypeVehicule(@Param("typeCarburant") String typeCarburant);

    @Query("SELECT DISTINCT g FROM Garage g " +
            "JOIN g.vehicules v " +
            "JOIN v.accessoires a " +
            "WHERE a.nom = :nomAccessoire")
    List<Garage> findGaragesByAccessoire(@Param("nomAccessoire") String nomAccessoire);
}
