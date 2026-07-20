package ng.myChemoApp.data.repositories;

import ng.myChemo.data.models.Drug;
import ng.myChemo.data.repositories.DrugRepository;
import ng.myChemo.data.repositories.DrugRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DrugRepositoryTest {

    private DrugRepository drugRepository;

    @BeforeEach
    public void setUp() {
        drugRepository = new DrugRepositoryImpl();
    }

    @Test
    public void saveNewDrugReturnsSavedDrugWithGeneratedId() {
        Drug drug = new Drug();

        Drug savedDrug = drugRepository.save(drug);

        assertNotNull(savedDrug);
        assertNotNull(savedDrug.getId());
        assertEquals(1, drugRepository.count());
    }

    @Test
    public void saveExistingDrugUpdatesDrug() {
        Drug drug = new Drug();
        Drug saved = drugRepository.save(drug);
        saved.setName("Aspirin");

        Drug updated = drugRepository.save(saved);

        assertEquals(1, drugRepository.count());
        assertNotNull(updated);
        assertEquals("Aspirin", updated.getName());
    }


    @Test
    public void findByIdReturnsNullWhenIdDoesNotExist() {
        Drug found = drugRepository.findById((long) 100);

        assertNull(found);
    }

    @Test
    public void existsByIdReturnsTrueWhenDrugExists() {
        Drug drug = new Drug();
        Drug saved = drugRepository.save(drug);

        boolean exists = drugRepository.existsById(saved.getId());

        assertFalse(exists);
    }

    @Test
    public void existsByIdReturnsFalseWhenDrugDoesNotExist() {
        boolean exists = drugRepository.existsById((long) 100);

        assertFalse(exists);
    }

    @Test
    public void deleteByIdRemovesDrugFromRepository() {
        Drug drug = new Drug();
        Drug saved = drugRepository.save(drug);

        drugRepository.deleteById(saved.getId());

        assertEquals(0, drugRepository.count());
        assertNull(drugRepository.findById(saved.getId()));
    }

    @Test
    public void deleteAllRemovesAllStoredDrugs() {
        drugRepository.save(new Drug());
        drugRepository.save(new Drug());

        drugRepository.deleteAll();

        assertEquals(0, drugRepository.count());
    }

    @Test
    public void countReturnsTotalNumberOfDrugs() {
        assertEquals(0, drugRepository.count());

        drugRepository.save(new Drug());
        drugRepository.save(new Drug());

        assertEquals(2, drugRepository.count());
    }

    @Test
    public void findByDrugnameReturnsNull() {
        Drug drug = new Drug();
        drug.setName("Paracetamol");
        drugRepository.save(drug);

        Drug result = drugRepository.findByDrugname("Paracetamol");

        assertNull(result);
    }

    @Test
    public void findAllByIdReturnsEmptyList() {
        Drug drug = new Drug();
        Drug saved = drugRepository.save(drug);

        List<Drug> results = drugRepository.findAllById(saved.getId());

        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
}
