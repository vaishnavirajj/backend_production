package com.digitalwallet.transaction_service.kafka;

import com.digitalwallet.transaction_service.entity.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class KafkaEventProducer {

    private static final Logger log = LoggerFactory.getLogger(KafkaEventProducer.class);
    private static final String TOPIC = "txn-initiated";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public KafkaEventProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public void sendTransactionEvent(String key, Transaction transaction) {
        try {
            // Serialize Transaction object to JSON String
            String jsonMessage = objectMapper.writeValueAsString(transaction);
            log.info("Sending to Kafka -> Topic: {}, Key: {}, Message: {}", TOPIC, key, jsonMessage);

            CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(TOPIC, key, jsonMessage);

            future.thenAccept(result -> {
                RecordMetadata metadata = result.getRecordMetadata();
                log.info("Kafka message sent successfully! Topic: {}, Partition: {}, Offset: {}",
                        metadata.topic(), metadata.partition(), metadata.offset());
            }).exceptionally(ex -> {
                log.error("Failed to send Kafka message: {}", ex.getMessage(), ex);
                return null;
            });
        } catch (Exception e) {
            log.error("Error serializing transaction to JSON", e);
        }
    }
}