package com.mychemo.data.repositories;

import com.mychemo.data.models.Batch;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchRepository extends MongoRepository<Batch, String> {

}
