package ng.myChemoApp.services;

import ng.myChemo.data.repositories.UserRepository;
import ng.myChemo.data.repositories.UserRepositoryImpl;
import ng.myChemo.dtos.reponses.RegisterUserResponse;
import ng.myChemo.dtos.requests.RegisterUserRequest;
import ng.myChemo.services.AuthService;
import ng.myChemo.services.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceImplTest {

    private AuthService authService;
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        userRepository = new UserRepositoryImpl();
        authService = new AuthServiceImpl(userRepository);
    }

    @Test
    public void testRegisterChemist_Successful() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("Chemist1");
        request.setPassword("password123");
        request.setFullName("Chemist One");

        RegisterUserResponse response = authService.registerChemist(request);

        assertNotNull(response);
        assertTrue(response.getMessage().contains("Chemist One"));
        assertEquals(1, userRepository.count());
    }

    @Test
    public void testRegisterChemist_WithSameUsernameDifferentCase_ThrowsException() {
        RegisterUserRequest request1 = new RegisterUserRequest();
        request1.setUsername("Chemist1");
        request1.setPassword("password123");
        request1.setFullName("Chemist One");
        authService.registerChemist(request1);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUsername("cHeMiSt1");
        request2.setPassword("password456");
        request2.setFullName("Chemist Two");

        assertThrows(IllegalArgumentException.class, () -> {
            authService.registerChemist(request2);
        });
        assertEquals(1, userRepository.count());
    }

    @Test
    public void testLogin_CaseInsensitiveUsername_Successful() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("DrSmith");
        request.setPassword("ExactPassword!123");
        request.setFullName("John Smith");
        authService.registerChemist(request);

        String status = authService.login("drsmith", "ExactPassword!123");
        assertEquals("Login successful", status);
    }

    @Test
    public void testLogin_IncorrectPasswordCaseSensitive_Fails() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("ChemistUser");
        request.setPassword("SecReT");
        request.setFullName("Test User");
        authService.registerChemist(request);

        String status = authService.login("chemistuser", "secret");
        assertEquals("Invalid credentials", status);
    }

    @Test
    public void testLogout_CaseInsensitive_Successful() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("LogUser");
        request.setPassword("pass");
        authService.registerChemist(request);

        String status = authService.logout("LOGUSER");
        assertEquals("Logout successful", status);
    }
}
