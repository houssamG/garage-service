package com.renault.garageservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;

    private int anneeFabrication;
    private String typeCarburant;
    private String nomModele;

    @ManyToOne
    @JoinColumn(name="garage_id")
    @JsonIgnore
    private Garage garage;

    @OneToMany(mappedBy="vehicule", cascade=CascadeType.ALL)
    private List<Accessoire> accessoires = new ArrayList<>();

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setAnneeFabrication(int anneeFabrication) {
        this.anneeFabrication = anneeFabrication;
    }

    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }

    public void setNomModele(String nomModele) {
        this.nomModele = nomModele;
    }

    public void setGarage(Garage garage) {
        this.garage = garage;
    }

    public void setAccessoires(List<Accessoire> accessoires) {
        this.accessoires = accessoires;
    }

    public Long getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public int getAnneeFabrication() {
        return anneeFabrication;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public String getNomModele() {
        return nomModele;
    }

    public Garage getGarage() {
        return garage;
    }

    public List<Accessoire> getAccessoires() {
        return accessoires;
    }
}
