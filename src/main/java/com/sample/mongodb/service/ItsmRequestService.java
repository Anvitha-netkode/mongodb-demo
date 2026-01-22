package com.sample.mongodb.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sample.mongodb.entity.ItsmRequest;
import com.sample.mongodb.repository.ItsmRequestRepository;

@Service
public class ItsmRequestService {

    private final ItsmRequestRepository repository;

    public ItsmRequestService(ItsmRequestRepository repository) {
        this.repository = repository;
    }

    public void insertSampleData() {
    	ItsmRequest request1 = new ItsmRequest();
    	request1.setRequest_Name("VPN connection through spring");
        request1.setDescription("VPN disconnects frequently");
        request1.setStatus("Completed");
        request1.setCategory("Network");
        request1.setDue_Date(LocalDateTime.of (2025, 8, 20, 0, 0)); // 2025-08-20 00:00
        request1.setOwner("Anvitha Tammana");
        request1.setCreated_By(new ItsmRequest.AuditInfo("Anvitha Tammana", LocalDateTime.of(2025, 8, 15, 14, 30)));
        request1.setLast_Modified_By(new ItsmRequest.AuditInfo("Anvitha Tammana", LocalDateTime.of(2025, 8, 19, 13, 0)));

        List<ItsmRequest> requests = Arrays.asList(request1);

        repository.saveAll(requests);

        System.out.println("Sample ITSM requests inserted into MongoDB");
    }
}

