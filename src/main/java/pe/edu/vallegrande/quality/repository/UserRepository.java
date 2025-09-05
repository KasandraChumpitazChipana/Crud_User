package pe.edu.vallegrande.quality.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.quality.model.User;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class UserRepository {

    private static final Logger logger = LoggerFactory.getLogger(UserRepository.class);
    
    // Lista thread-safe para simulación en memoria
    private final List<User> users = new CopyOnWriteArrayList<>();

    public List<User> getAllUsers() {
        logger.debug("Retrieving all users from repository. Total: {}", users.size());
        return new ArrayList<>(users);
    }

    public User saveUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        
        users.add(user);
        logger.debug("User saved successfully with ID: {}", user.getId());
        return user;
    }

    public Optional<User> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        
        return users.stream()
                .filter(user -> id.equals(user.getId()))
                .findFirst();
    }

    public boolean deleteUser(String id) {
        if (id == null) {
            return false;
        }
        
        boolean removed = users.removeIf(user -> id.equals(user.getId()));
        if (removed) {
            logger.debug("User deleted successfully with ID: {}", id);
        }
        return removed;
    }

    public boolean existsById(String id) {
        if (id == null) {
            return false;
        }
        
        return users.stream()
                .anyMatch(user -> id.equals(user.getId()));
    }
}