package ng.myChemo.data.repositories;

import ng.myChemo.data.models.User;

import java.util.List;

public interface UserRepository {
    User save(User user);
    User findById(Long id);
    User findByUsername(String username);
    boolean existsById(Long id);
    void deleteById(Long id);
    void deleteAll();
    long count();
    List<User> findAllById(Long id);

}
