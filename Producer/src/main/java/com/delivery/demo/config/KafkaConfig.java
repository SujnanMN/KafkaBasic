package com.delivery.demo.config;

import com.delivery.demo.constants.KafkaConstants;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic newTopic() {
        return TopicBuilder
                .name(KafkaConstants.LOCATION_DETAILS)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
