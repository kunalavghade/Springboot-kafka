package com.spring.kafka.com.spring.kafka.kafka;

import ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducer.class);
    private KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    };

    public void sendMassage(String message) {
        LOGGER.info(String.format("message %s", message));
        kafkaTemplate.send("javatopic",message);
    }

}
