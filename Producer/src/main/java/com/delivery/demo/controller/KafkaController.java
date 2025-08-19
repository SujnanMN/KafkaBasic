package com.delivery.demo.controller;

import com.delivery.demo.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.logging.Logger;

@RestController
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    private Logger logger = Logger.getLogger(KafkaController.class.getName());

    @PostMapping("/update")
    public ResponseEntity<?> update() {
        kafkaService.updateLocation();
        logger.info("Successfully updated");
        return new ResponseEntity<>(Map.of("Updated successfully",""),HttpStatus.OK);
    }
}
