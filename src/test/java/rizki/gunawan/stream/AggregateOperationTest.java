package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.Comparator;

import org.junit.jupiter.api.Test;

public class AggregateOperationTest {
    @Test
    public void testMax() {
        Arrays.asList("Rizki", "Gunawan", "Programmer", "Zaman", "Now")
                .stream()
                .max(Comparator.naturalOrder())
                .ifPresent(System.out::println);
    }

    @Test
    public void testMin() {
        Arrays.asList("Rizki", "Gunawan", "Programmer", "Zaman", "Now")
                .stream()
                .min(Comparator.naturalOrder())
                .ifPresent(System.out::println);
    }

    @Test
    public void testCount() {
        long count = Arrays.asList("Rizki", "Gunawan", "Programmer", "Zaman", "Now")
                .stream()
                .count();
        System.out.println(count);
    }

    @Test
    public void testSum() {
        System.out.println(Arrays.asList(1, 2, 3, 4, 5)
                .stream()
                .reduce(0, (result, value) -> result + value));
    }

    @Test
    public void testFactorial() {
        System.out.println(Arrays.asList(1, 2, 3, 4, 5)
                .stream()
                .reduce(1, (result, value) -> result * value));
    }
}