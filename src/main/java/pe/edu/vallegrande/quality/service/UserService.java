package pe.edu.vallegrande.quality.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import java.util.*;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        logger.info("Getting all users from repository");
        List<User> users = userRepository.getAllUsers();
        return sortUsersByName(users);
    }

    public User createUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        
        validateUser(user);
        
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        
        logger.info("Saving user with ID: {}", user.getId());
        return userRepository.saveUser(user);
    }

    public Optional<User> findUserById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        
        logger.info("Finding user by ID: {}", id);
        return userRepository.findById(id);
    }

    public boolean deleteUser(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        
        logger.info("Deleting user with ID: {}", id);
        return userRepository.deleteUser(id);
    }

    private void validateUser(User user) {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("User name is required");
        }
        
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("User email is required");
        }
        
        if (!isValidEmail(user.getEmail())) {
            throw new IllegalArgumentException("Invalid email format");
        }
        
        if (user.getAge() == null || user.getAge() < 0) {
            throw new IllegalArgumentException("Valid age is required");
        }
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private List<User> sortUsersByName(List<User> users) {
        if (users == null || users.isEmpty()) {
            return new ArrayList<>();
        }
        
        users.sort((user1, user2) -> {
            if (user1.getName() == null) return 1;
            if (user2.getName() == null) return -1;
            return user1.getName().compareToIgnoreCase(user2.getName());
        });
        
        return users;
    }
}