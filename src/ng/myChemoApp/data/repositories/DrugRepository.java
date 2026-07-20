package ng.myChemo.data.repositories;

import ng.myChemo.data.models.Drug;


import java.util.List;

public interface DrugRepository {
    Drug save(Drug drug);
    Drug findById(Long id);
    Drug findByDrugname(String drugname);
    boolean existsById(Long id);
    void deleteById(Long id);
    void deleteAll();
    long count();
    List<Drug> findAllById(Long id);
}
