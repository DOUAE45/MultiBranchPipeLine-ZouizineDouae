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
    public void testMultiplication() {
        assertEquals(15, App.multiplication(5, 3));
    }

    @Test
    public void testMultiplicationZero() {
        assertEquals(0, App.multiplication(5, 0));
    }
}