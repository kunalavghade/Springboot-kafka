package com.spring.kafka.com.spring.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    // build new Topic
    @Bean
    public NewTopic javaTopic() {
        return TopicBuilder.name("javatopic").build();
    }

}
