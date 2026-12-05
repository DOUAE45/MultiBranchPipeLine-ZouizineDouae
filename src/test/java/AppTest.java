import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(8, App.addition(5, 3));
    }

    @Test
    public void testAdditionNegative() {
        assertEquals(0, App.addition(-5, 5));
    }

    @Test
    public void testSoustraction() {
        assertEquals(2, App.soustraction(5, 3));
    }
}