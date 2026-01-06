import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NextDayCalculatorTest {

    @Test
    void testNextDay() {
        int[] result = NextDayCalculator.nextDay(1, 1, 2018);
        assertArrayEquals(new int[]{2, 1, 2018}, result);
    }

    @Test
    void testEndOfMonth() {
        int[] result = NextDayCalculator.nextDay(31, 1, 2018);
        assertArrayEquals(new int[]{1, 2, 2018}, result);
    }

    @Test
    void testEndOfYear() {
        int[] result = NextDayCalculator.nextDay(31, 12, 2018);
        assertArrayEquals(new int[]{1, 1, 2019}, result);
    }
}
