import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testValidUsername() {
        Login login = new Login();
        login.setUsername("ab_cd");
        
        assertTrue(login.checkUserName());
    }

    @Test
    public void testInvalidUsername() {
        Login login = new Login();
        login.setUsername("abcdef"); // no underscore + too long
        
        assertFalse(login.checkUserName());
    }
}