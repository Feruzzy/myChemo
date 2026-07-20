package ng.myChemo.data.repositories;

import ng.myChemo.data.models.Drug;


import java.util.ArrayList;
import java.util.List;

public class DrugRepositoryImpl implements DrugRepository{
    private int count;
    private final List<Drug> drugs = new ArrayList<>();
    private long idCounter = 1;


    @Override
    public Drug save(Drug drug) {
        if(drug.getId()==null){
            drug.setId(idCounter);
            idCounter++;
            drugs.add(drug);
        }
        else {
            int index = drugs.indexOf(drug);
            if(index != -1){
                drugs.set(index, drug);
            }
            else {
                drugs.add(drug);
            }
        }
        return drug;
    }

    private void updateExisting(Drug drug) {
        deleteById(drug.getId());
        drugs.add(drug);

    }

    @Override
    public void deleteById(Long id) {
        drugs.removeIf(drug -> drug.getId().equals(id));
    }



    @Override
    public void deleteAll() {
        drugs.clear();
    }

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public List<Drug> findAllById(Long id) {
        return List.of();
    }

    @Override
    public Drug findById(Long id) {
        Drug drug = new Drug();
        drug.setId(id);

        int index = drugs.indexOf(drug);
        if(index != -1){
            return drugs.get(index);
        }
        return null;

    }

    @Override
    public Drug findByDrugname(String Drugname) {
        return null;
    }

    @Override
    public boolean existsById(Long id) {
        Drug drug = new Drug();
        drug.setId(id);
        return drugs.contains(drug);
    }
}
