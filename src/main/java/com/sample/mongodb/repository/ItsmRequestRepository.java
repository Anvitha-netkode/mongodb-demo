package com.sample.mongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sample.mongodb.entity.ItsmRequest;

public interface ItsmRequestRepository extends MongoRepository<ItsmRequest, String> {
}
