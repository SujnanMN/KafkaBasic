package com.delivery.demo.service;

import com.delivery.demo.constants.KafkaConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public boolean updateLocation() {

        kafkaTemplate
                .send(KafkaConstants.LOCATION_DETAILS,Math.random()+" " + Math.random());
        return true;
    }
}
