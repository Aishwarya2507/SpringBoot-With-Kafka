package com.SpringBootCrudAPI.s.WithKakfa.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String TOPIC = "user_events";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(String message){
        System.out.println("📤 Sending event → " + message);
        kafkaTemplate.send(TOPIC, message);
    }

}
