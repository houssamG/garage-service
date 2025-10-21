package com.renault.garageservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic vehicleTopic() {
        return new NewTopic("vehicule-topic", 1, (short) 1);
    }
}
