package com.fitness.activity_service.Repository;

import com.fitness.activity_service.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityRepository extends MongoRepository<Activity, String> {
}
