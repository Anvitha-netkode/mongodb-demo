package com.sample.mongodb.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.sample.mongodb.service.ItsmRequestService;

@Component
public class DataLoader implements CommandLineRunner {

    private final ItsmRequestService requestService;

    public DataLoader(ItsmRequestService requestService) {
        this.requestService = requestService;
    }

    @Override
    public void run(String... args) {
        requestService.insertSampleData();
    }
}

