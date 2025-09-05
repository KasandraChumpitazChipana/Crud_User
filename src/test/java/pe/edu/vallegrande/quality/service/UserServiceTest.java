package pe.edu.vallegrande.quality.service;

import org.junit.jupiter.api.Test;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void createUser_ShouldCreateUserWithId() {
        // Arrange
        UserRepository repo = new UserRepository();
        UserService service = new UserService(repo);
        User user = new User(null, "Test User", "test@example.com", 25);

        // Act
        User result = service.createUser(user);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("Test User", result.getName());
    }
}