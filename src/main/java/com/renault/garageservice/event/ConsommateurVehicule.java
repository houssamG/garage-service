package com.renault.garageservice.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsommateurVehicule {
    @KafkaListener(topics="vehicule-topic", groupId="garage-group")
    public void consommer(String message){
        System.out.println("Evénement reçu : " + message);
    }
}
