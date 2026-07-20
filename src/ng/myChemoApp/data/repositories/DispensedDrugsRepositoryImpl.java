package ng.myChemo.data.repositories;




import ng.myChemo.data.models.DispensedDrugs;


import java.util.ArrayList;
import java.util.List;

public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private int count;
    private final List<DispensedDrugs> dispensedDrugsList = new ArrayList<>();
    private long idCounter = 1;


    @Override
    public DispensedDrugs save(DispensedDrugs dispensedDrug) {
        if(dispensedDrug.getId()==null){
            dispensedDrug.setId(idCounter);
            idCounter++;
            dispensedDrugsList.add(dispensedDrug);
        }
        else {
            int index = dispensedDrugsList.indexOf(dispensedDrug);
            if(index != -1){
                dispensedDrugsList.set(index, dispensedDrug);
            }
            else {
                dispensedDrugsList.add(dispensedDrug);
            }
        }
        return dispensedDrug;
    }

    private void updateExisting(DispensedDrugs dispensedDrug) {
        deleteById(dispensedDrug.getId());
        dispensedDrugsList.add(dispensedDrug);

    }

    @Override
    public void deleteById(Long id) {

        dispensedDrugsList.removeIf(dispensedDrug -> dispensedDrug.getId().equals(id));
    }



    @Override
    public void deleteAll() {

        dispensedDrugsList.clear();
    }

    @Override
    public long count() {
        return dispensedDrugsList.size();
    }

    @Override
    public List<DispensedDrugs> findAllById(Long id) {
        return List.of();
    }

    @Override
    public DispensedDrugs findById(Long id) {
        DispensedDrugs dispensedDrug = new DispensedDrugs();
        dispensedDrug.setId(id);

        int index = dispensedDrugsList.indexOf(dispensedDrug);
        if(index != -1){
            return dispensedDrugsList.get(index);
        }
        return null;

    }

    @Override
    public DispensedDrugs findByDispensedDrugsnames(String DispensedDrugsnames) {
        return null;
    }



    @Override
    public boolean existsById(Long id) {
        DispensedDrugs dispensedDrug = new DispensedDrugs();
        dispensedDrug.setId(id);
        return dispensedDrugsList.contains(dispensedDrug);
    }
}
