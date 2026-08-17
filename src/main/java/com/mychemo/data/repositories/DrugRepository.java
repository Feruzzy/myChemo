package com.mychemo.data.repositories;

import com.mychemo.data.models.Batch;
import com.mychemo.data.models.Drug;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DrugRepository extends MongoRepository<Drug, String> {

}
