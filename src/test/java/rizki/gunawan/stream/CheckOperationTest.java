package rizki.gunawan.stream;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class CheckOperationTest {
    @Test
    public void testAnyMatch() {
        System.out.println(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .anyMatch(number -> number > 9));
    }

    @Test
    public void testAllMatch() {
        System.out.println(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .allMatch(number -> number < 11));
    }

    @Test
    public void testNoneMatch() {
        System.out.println(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .noneMatch(number -> number > 10));
    }
}
