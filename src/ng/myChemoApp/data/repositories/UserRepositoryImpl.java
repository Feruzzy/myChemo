package ng.myChemo.data.repositories;


import ng.myChemo.data.models.User;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {

    private int count;
    private final List<User> users = new ArrayList<>();
    private long idCounter = 1;

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idCounter);
            idCounter++;
            users.add(user);
        } else {
            int index = users.indexOf(user);
            if (index != -1) {
                users.set(index, user);
            } else {
                users.add(user);
            }
        }
        return user;
    }

    private void updateExisting(User user) {
        deleteById(user.getId());
        users.add(user);
    }

    @Override
    public void deleteById(Long id) {
        users.removeIf(user -> user.getId().equals(id));
    }

    @Override
    public void deleteAll() {
        users.clear();
    }

    @Override
    public long count() {
        return users.size();
    }

    @Override
    public List<User> findAllById(Long id) {
        return List.of();
    }

    @Override
    public User findById(Long id) {
        User user = new User();
        user.setId(id);

        int index = users.indexOf(user);
        if (index != -1) {
            return users.get(index);
        }
        return null;
    }

    @Override
    public User findByUsername(String username) {
        if (username == null) {
            return null;
        }
        for (User user : users) {
            if (user.getUsername() != null && user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public boolean existsById(Long id) {
        User user = new User();
        user.setId(id);
        return users.contains(user);
    }
}