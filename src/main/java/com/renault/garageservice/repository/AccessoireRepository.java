package com.renault.garageservice.repository;

import com.renault.garageservice.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccessoireRepository extends JpaRepository<Accessoire, Long> {
    List<Accessoire> findByVehiculeId(Long vehiculeId);
}
