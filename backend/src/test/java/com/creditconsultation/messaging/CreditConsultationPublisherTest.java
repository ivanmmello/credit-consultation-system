package com.creditconsultation.messaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreditConsultationPublisherTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private CreditConsultationPublisher publisher;

    @Test
    void publishConsultationEvent_ShouldSendEventToKafka() {
        String eventType = "NFSE_CONSULTATION";
        String searchParameter = "7891011";

        publisher.publishConsultationEvent(eventType, searchParameter);

        ArgumentCaptor<String> topicCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<Map> eventCaptor = ArgumentCaptor.forClass(Map.class);
        
        verify(kafkaTemplate).send(topicCaptor.capture(), eventCaptor.capture());
        
        assertEquals("credit-consultation-events", topicCaptor.getValue());
        
        Map<String, Object> event = eventCaptor.getValue();
        assertEquals(eventType, event.get("eventType"));
        assertEquals(searchParameter, event.get("searchParameter"));
        assertEquals("credit-consultation-api", event.get("service"));
        assertNotNull(event.get("timestamp"));
        assertTrue(event.get("timestamp") instanceof String);
    }

    @Test
    void publishConsultationEvent_ShouldSendCreditConsultationEvent() {
        String eventType = "CREDIT_CONSULTATION";
        String searchParameter = "123456";

        publisher.publishConsultationEvent(eventType, searchParameter);

        ArgumentCaptor<Map> eventCaptor = ArgumentCaptor.forClass(Map.class);
        verify(kafkaTemplate).send(eq("credit-consultation-events"), eventCaptor.capture());
        
        Map<String, Object> event = eventCaptor.getValue();
        assertEquals("CREDIT_CONSULTATION", event.get("eventType"));
        assertEquals("123456", event.get("searchParameter"));
        assertEquals("credit-consultation-api", event.get("service"));
        assertNotNull(event.get("timestamp"));
    }

    @Test
    void publishConsultationEvent_ShouldCallKafkaTemplateOnce() {
        publisher.publishConsultationEvent("TEST_EVENT", "test-param");

        verify(kafkaTemplate, times(1)).send(anyString(), any(Map.class));
    }
}