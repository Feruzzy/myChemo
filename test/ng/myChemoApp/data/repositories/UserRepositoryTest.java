package ng.myChemoApp.data.repositories;


import ng.myChemo.data.models.User;
import ng.myChemo.data.repositories.UserRepository;

import ng.myChemo.data.repositories.UserRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class UserRepositoryTest {

    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        userRepository = new UserRepositoryImpl();
    }

    @Test
    public void test() {
        assertEquals(0, userRepository.count());
    }

    @Test
    public void saveNewUser_countIsOneTest() {
        userRepository.save(new User("alice"));
        assertEquals(1, userRepository.count());
    }


    @Test
    public void updateExistingUser_countDoesNotIncreaseTest() {
        User user = new User("alice");
        User savedUser = userRepository.save(user);
        userRepository.save(savedUser);
        assertEquals(1, userRepository.count());
    }


    @Test
    public void deleteById_countDecreasesTest() {
        User user1 = userRepository.save(new User("alice"));
        User user2 = userRepository.save(new User("bob"));
        assertEquals(2, userRepository.count());

        userRepository.deleteById(user1.getId());
        assertEquals(1, userRepository.count());
        assertNull(userRepository.findById(user1.getId()));
    }

    @Test
    public void deleteAll_countIsZeroTest() {
        userRepository.save(new User("alice"));
        userRepository.save(new User("bob"));
        userRepository.deleteAll();
        assertEquals(0, userRepository.count());
    }


}