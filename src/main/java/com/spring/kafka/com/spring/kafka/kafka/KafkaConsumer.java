package com.spring.kafka.com.spring.kafka.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

import static org.slf4j.Logger.*;

@Configuration
public class KafkaConsumer {


    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducer.class);

    // add listener to get topic
    @KafkaListener(topics = "javatopic", groupId = "mygroup")
    public void consume(String message) {
        LOGGER.info(String.format("Message received -> %s",message));
    }

}
