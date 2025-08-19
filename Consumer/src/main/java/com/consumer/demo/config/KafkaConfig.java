package com.consumer.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConfig {

    @KafkaListener(topics = "location_topic", groupId = "group-1")
    public void  receive(String msg) {
        System.out.println(msg);
    }
}
