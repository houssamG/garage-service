package com.renault.garageservice.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Garage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String adresse;


    private String telephone;
    private String email;

    @OneToMany(mappedBy="garage", cascade=CascadeType.ALL)
    private List<OpeningTime> horairesOuverture = new ArrayList<>();

    @OneToMany(mappedBy="garage", cascade=CascadeType.ALL)
    private List<Vehicule> vehicules = new ArrayList<>();

    public void setVehicules(List<Vehicule> vehicules) {
        this.vehicules = vehicules;
    }

    public void setHorairesOuverture(List<OpeningTime> horairesOuverture) {
        this.horairesOuverture = horairesOuverture;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public List<OpeningTime> getHorairesOuverture() {
        return horairesOuverture;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }
}
