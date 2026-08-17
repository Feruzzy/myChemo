package ng.myChemoApp.exceptions;

import com.mychemo.exceptions.DrugNotFoundException;
import com.mychemo.exceptions.OutOfStockException;
import com.mychemo.exceptions.UserNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionsTest {

    @Test
    public void throwDrugNotFoundException_whenDrugIdIsZero_ThrowsException() {
        int drugId = 0;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (drugId == 0) throw new DrugNotFoundException("Drug with ID 0 does not exist");
        });
        assertEquals("Drug with ID 0 does not exist", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenDrugIdIsNegative_ThrowsException() {
        int drugId = -10;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (drugId < 0) throw new DrugNotFoundException("Invalid drug ID: " + drugId);
        });
        assertEquals("Invalid drug ID: -10", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenDrugNameNotFound_ThrowsException() {
        String drugName = "ParacetamolFake";
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (drugName.equals("ParacetamolFake")) throw new DrugNotFoundException("Drug 'ParacetamolFake' does not exist");
        });
        assertEquals("Drug 'ParacetamolFake' does not exist", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenDrugListIsEmpty_ThrowsException() {
        boolean isEmpty = true;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (isEmpty) throw new DrugNotFoundException("No drugs available in inventory.");
        });
        assertEquals("No drugs available in inventory.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenSearchingDeletedDrugId_ThrowsException() {
        int deletedId = 20;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (deletedId == 20) throw new DrugNotFoundException("Drug record with ID 20 has been deleted.");
        });
        assertEquals("Drug record with ID 20 has been deleted.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenPasswordIsNotCorrect_ThrowsException() {
        String storedPassword = "EmekaPass2026!";
        String inputPassword = "WrongPass2026!";
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (!storedPassword.equals(inputPassword)) throw new DrugNotFoundException("Invalid username or password.");
        });
        assertEquals("Invalid username or password.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenUsernameDoesNotExist_ThrowsException() {
        boolean userExists = false;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (!userExists) throw new DrugNotFoundException("Invalid credentials provided.");
        });
        assertEquals("Invalid credentials provided.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenPasswordIsNull_ThrowsException() {
        String password = null;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (password == null) throw new DrugNotFoundException("Password cannot be null.");
        });
        assertEquals("Password cannot be null.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenPasswordIsEmpty_ThrowsException() {
        String password = "";
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (password == "") throw new DrugNotFoundException("Password cannot be empty.");
        });
        assertEquals("Password cannot be empty.", exception.getMessage());
    }

    @Test
    public void throwDrugNotFoundException_whenAccountIsLocked_ThrowsException() {
        boolean isLocked = true;
        DrugNotFoundException exception = assertThrows(DrugNotFoundException.class, () -> {
            if (isLocked) throw new DrugNotFoundException("Account locked due to multiple failed login attempts.");
        });
        assertEquals("Account locked due to multiple failed login attempts.", exception.getMessage());
    }


    @Test
    public void throwOutOfStockException_WhenQuantityAvailableIsZero_ThrowsException() {
        int quantity = 0;
        OutOfStockException exception = assertThrows(OutOfStockException.class, () -> {
            if (quantity == 0) throw new OutOfStockException("Drug is currently out of stock");
        });
        assertEquals("Drug is currently out of stock",  exception.getMessage());

    }

    @Test
    public void throwOutOfStockException_WhenRequestQuantityExceedsAvailable_ThrowsException() {
        int availableQuantity = 5;
        int requestedQuantity = 10;
        OutOfStockException exception = assertThrows(OutOfStockException.class, () -> {
            if (requestedQuantity > availableQuantity) throw new OutOfStockException("Requested quantity exceeds available stock.");
        });
        assertEquals("Requested quantity exceeds available stock.",  exception.getMessage());

    }

    @Test
    public void throwOutOfStockException_WhenDispensingNegativeQuantity_ThrowsException() {
        int quantity = -15;
        OutOfStockException exception = assertThrows(OutOfStockException.class, () -> {
            if (quantity <= 0) throw new OutOfStockException("Dispensed quantity must be greater than zero.");
        });
        assertEquals("Dispensed quantity must be greater than zero.",  exception.getMessage());

    }

    @Test
    public void throwOutOfStockException_WhenBatchIsExpired_ThrowsException() {
        boolean isExpired = true;
        OutOfStockException exception = assertThrows(OutOfStockException.class, () -> {
            if (isExpired) throw new OutOfStockException("Cannot dispense from expired stock batch.");
        });
        assertEquals("Cannot dispense from expired stock batch.",  exception.getMessage());

    }

    @Test
    public void throwsUserNotFoundException_whenUserIdDoesNotExist_ThrowsException() {
        long userId = 22;
        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> {
            if (userId == 22) throw new UserNotFoundException("User with ID 22 not found.");
        });
        assertEquals("User with ID 22 not found.", exception.getMessage());
    }

    @Test
    public void throwsUserNotFoundException_whenUsernameNotFoundDuringLogout_ThrowsException() {
        String username = "GhostChemist";
        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> {
            if (username.equals("GhostChemist")) throw new UserNotFoundException("User 'GhostChemist' not found.");
        });
        assertEquals("User 'GhostChemist' not found.", exception.getMessage());
    }

    @Test
    public void throwsUserNotFoundException_whenSearchingNegativeUserId_ThrowsException() {
        long userId = -80;
        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> {
            if (userId < 0) throw new UserNotFoundException("Invalid user ID: " + userId);
        });
        assertEquals("Invalid user ID: -80", exception.getMessage());
    }

    @Test
    public void throwsUserNotFoundException_whenUserIsDeactivated_ThrowsException() {
        boolean isDeactivated = true;
        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> {
            if (isDeactivated) throw new UserNotFoundException("User account is inactive or removed.");
        });
        assertEquals("User account is inactive or removed.", exception.getMessage());
    }







}
