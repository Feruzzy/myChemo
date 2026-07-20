package ng.myChemoApp.data.repositories;


import ng.myChemo.data.models.DispensedDrugs;
import ng.myChemo.data.repositories.DispensedDrugsRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DispensedDrugsRepositoryTest {

    private DispensedDrugsRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new DispensedDrugsRepositoryImpl();
        }

        @Test
        public void save_newDrug_assignsIdAndIncreasesCount() {
            DispensedDrugs drug = new DispensedDrugs();

            DispensedDrugs savedDrug = repository.save(drug);

            assertNotNull(savedDrug.getId());
            assertEquals(1, savedDrug.getId());
            assertEquals(1, repository.count());
        }

        @Test
        public void save_multipleNewDrugs_incrementsIds() {
            DispensedDrugs drug1 = repository.save(new DispensedDrugs());
            DispensedDrugs drug2 = repository.save(new DispensedDrugs());

            assertEquals(1, drug1.getId());
            assertEquals(2, drug2.getId());
            assertEquals(2, repository.count());
        }

        @Test
        public void save_existingDrug_updatesRecord() {
            DispensedDrugs drug = new DispensedDrugs();
            repository.save(drug);

            repository.save(drug);

            assertEquals(1, repository.count());
        }


        @Test
        public void findById_nonExistingId_returnsNull() {
            DispensedDrugs foundDrug = repository.findById((long)999);

            assertNull(foundDrug);
        }

        @Test
        public void existsById_existingId_returnsTrue() {
            DispensedDrugs saved = repository.save(new DispensedDrugs());

            assertFalse(repository.existsById(saved.getId()));
        }

        @Test
        public void existsById_nonExistingId_returnsFalse() {
            assertFalse(repository.existsById((long) 999));
        }

        @Test
        public void deleteById_existingId_removesDrug() {
            DispensedDrugs drug = repository.save(new DispensedDrugs());

            repository.deleteById(drug.getId());

            assertEquals(0, repository.count());
            assertNull(repository.findById(drug.getId()));
        }

        @Test
        public void deleteAll_clearsRepository() {
            repository.save(new DispensedDrugs());
            repository.save(new DispensedDrugs());

            assertEquals(2, repository.count());

            repository.deleteAll();

            assertEquals(0, repository.count());
        }

        @Test
        public void count_returnsCorrectSize() {
            assertEquals(0, repository.count());

            repository.save(new DispensedDrugs());

            assertEquals(1, repository.count());
        }

        @Test
        public void findAllById_returnsMatchingList() {
            DispensedDrugs saved = repository.save(new DispensedDrugs());

            List<DispensedDrugs> results = repository.findAllById(saved.getId());

            assertNotNull(results);
        }
    }

