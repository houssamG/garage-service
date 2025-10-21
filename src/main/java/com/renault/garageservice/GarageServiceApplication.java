package com.renault.garageservice;

import com.renault.garageservice.entity.*;
import com.renault.garageservice.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Arrays;

@SpringBootApplication
public class GarageServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GarageServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(GarageRepository garageRepository,
							   VehiculeRepository vehiculeRepository,
							   AccessoireRepository accessoireRepository) {
		return args -> {

			Garage garage1 = Garage.builder()
					.nom("Garage Central")
					.adresse("123 Rue Principale")
					.telephone("0600000001")
					.email("central@renault.com")
					.build();

			OpeningTime ot1 = new OpeningTime();
			ot1.setDay(DayOfWeek.MONDAY);
			ot1.setStartTime(LocalTime.of(8,0));
			ot1.setEndTime(LocalTime.of(18,0));
			ot1.setGarage(garage1);

			OpeningTime ot2 = new OpeningTime();
			ot2.setDay(DayOfWeek.TUESDAY);
			ot2.setStartTime(LocalTime.of(8,0));
			ot2.setEndTime(LocalTime.of(18,0));
			ot2.setGarage(garage1);

			garage1.setHorairesOuverture(Arrays.asList(ot1, ot2));

			garageRepository.save(garage1);

			Garage garage2 = Garage.builder()
					.nom("Garage Sud")
					.adresse("45 Avenue Sud")
					.telephone("0600000002")
					.email("sud@renault.com")
					.build();

			OpeningTime ot3 = new OpeningTime();
			ot3.setDay(DayOfWeek.WEDNESDAY);
			ot3.setStartTime(LocalTime.of(9,0));
			ot3.setEndTime(LocalTime.of(17,0));
			ot3.setGarage(garage2);

			garage2.setHorairesOuverture(Arrays.asList(ot3));

			garageRepository.save(garage2);

			Vehicule v1 = Vehicule.builder()
					.marque("Renault")
					.nomModele("Clio")
					.anneeFabrication(2020)
					.typeCarburant("Essence")
					.garage(garage1)
					.build();

			Vehicule v2 = Vehicule.builder()
					.marque("Renault")
					.nomModele("Megane")
					.anneeFabrication(2019)
					.typeCarburant("Diesel")
					.garage(garage1)
					.build();

			vehiculeRepository.saveAll(Arrays.asList(v1, v2));

			Vehicule v3 = Vehicule.builder()
					.marque("Renault")
					.nomModele("Captur")
					.anneeFabrication(2021)
					.typeCarburant("Essence")
					.garage(garage2)
					.build();

			vehiculeRepository.save(v3);

			Accessoire a1 = Accessoire.builder()
					.nom("GPS")
					.description("GPS intégré")
					.prix(200)
					.type("Electronique")
					.vehicule(v1)
					.build();

			Accessoire a2 = Accessoire.builder()
					.nom("Siège Bébé")
					.description("Siège bébé ISOFIX")
					.prix(150)
					.type("Sécurité")
					.vehicule(v1)
					.build();

			Accessoire a3 = Accessoire.builder()
					.nom("Caméra Recul")
					.description("Caméra de recul arrière")
					.prix(180)
					.type("Sécurité")
					.vehicule(v3)
					.build();

			accessoireRepository.saveAll(Arrays.asList(a1, a2, a3));

			System.out.println("Données initiales insérées !");
		};
	}
}
