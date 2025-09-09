package com.creditconsultation.messaging;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Component
public class CreditConsultationPublisher {
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    private static final String TOPIC = "credit-consultation-events";

    public void publishConsultationEvent(String eventType, String searchParameter) {
        Map<String, Object> event = new HashMap<>();
        event.put("eventType", eventType);
        event.put("searchParameter", searchParameter);
        event.put("timestamp", LocalDateTime.now().toString());
        event.put("service", "credit-consultation-api");
        
        kafkaTemplate.send(TOPIC, event);
    }
}