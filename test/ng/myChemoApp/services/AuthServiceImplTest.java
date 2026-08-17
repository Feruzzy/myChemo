package ng.myChemoApp.services;

import com.mychemo.data.repositories.UserRepository;
import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;
import com.mychemo.services.AuthService;
import com.mychemo.services.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceImplTest {

    private AuthService authService;
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        userRepository = new UserRepositoryImpl();
        userRepository.deleteAll();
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
    public void testLogin_NonExistentUsername_ReturnsInvalidCredentials() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("UnknownPharmacist");
        request.setPassword("SomePassword123");
        request.setFullName("Unknown User");
        String status = authService.login("UnknownPharmacist", "SomePassword123");
        assertEquals("Invalid credentials", status);

    }

    @Test
    public void testLogin_NullUsername_ReturnsInvalidCredentials() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername(null);
        request.setPassword("MySecretePass123");
        request.setFullName("null User");
        String status = authService.login(null, "MySecretePass123");
        assertEquals("Invalid credentials", status);
    }

    @Test
    public void testLogin_NullPassword_ReturnsInvalidCredentials() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("Freddy");
        request.setPassword(null);
        request.setFullName("Freddy User");
        String status = authService.login("Freddy", null);
        assertEquals("Invalid credentials", status);
    }

    @Test
    public void testLogin_BothUserNameAndPasswordNull_ReturnsInvalidCredentials() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername(null);
        request.setPassword(null);
        request.setFullName("null User");
        String status = authService.login(null, null);
        assertEquals("Invalid credentials", status);
    }


    @Test
    public void testLogin_WhenMultipleUsersExist_AuthenticatesCorrectUser() {
        RegisterUserRequest request1 = new RegisterUserRequest();
        request1.setUsername("SamuelOkoro");
        request1.setPassword("Sampass123");
        request1.setFullName("Samuel Okoro");
        authService.registerChemist(request1);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUsername("VictoriaNnamdi");
        request2.setPassword("Vicpass456");
        request2.setFullName("Victoria Nnamdi");
        authService.registerChemist(request2);
        String status = authService.login("VictoriaNnamdi", "Vicpass456");
        assertEquals("Login successful", status);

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


    @Test
    public void testLogout_NonExistentUser_ReturnsUserNotFound() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("GhostChemist");
        request.setPassword("NobodyPass123");
        String status = authService.logout("GhostChemist");
        assertEquals("User not found", status);
    }

    @Test
    public void testLogout_NullUsername_ReturnsInvalidUserName() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername(null);
        request.setPassword("MySecretePass123");
        String status = authService.logout(null);
        assertEquals("Invalid username", status);
    }

    @Test
    public void testLogout_EmptyUsername_ReturnsInvalidUsername() {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername("");
        request.setPassword("MySecretePass123");
        String status = authService.logout("");
        assertEquals("Invalid username", status);
    }

    @Test
    public void testLogout_AfterMultipleUsersRegistered_LogoutCorrectTargetUser() {
        RegisterUserRequest request1 = new RegisterUserRequest();
        request1.setUsername("TitiFemi");
        request1.setPassword("Titipass123");
        request1.setFullName("TitiFemi");
        authService.registerChemist(request1);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUsername("TimothyIsreal");
        request2.setPassword("Timpass456");
        request2.setFullName("Timothy Isreal");
        authService.registerChemist(request2);
        String status = authService.logout("TitiFemi");
        assertEquals("Logout successful", status);

    }


}

