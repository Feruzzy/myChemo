package com.mychemo.data.repositories;

import com.mychemo.data.models.DispensedDrugs;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.List;

public interface DispensedDrugsRepository extends MongoRepository<DispensedDrugs, String> {
    List<DispensedDrugs> findAllById(Long id);
}
