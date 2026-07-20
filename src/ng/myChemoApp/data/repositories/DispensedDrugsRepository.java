package ng.myChemo.data.repositories;

import ng.myChemo.data.models.DispensedDrugs;


import java.util.List;

public interface DispensedDrugsRepository {
    DispensedDrugs save(DispensedDrugs dispensedDrug);
    DispensedDrugs findById(Long id);
    DispensedDrugs findByDispensedDrugsnames(String DispensedDrugsnames);
    boolean existsById(Long id);
    void deleteById(Long id);
    void deleteAll();
    long count();
    List<DispensedDrugs> findAllById(Long id);
}
