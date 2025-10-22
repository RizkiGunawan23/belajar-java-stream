package rizki.gunawan.stream;

import java.util.stream.IntStream;
import java.util.stream.LongStream;

import org.junit.jupiter.api.Test;

public class PrimitiveStreamTest {
    @Test
    public void testCreate() {
        IntStream.of(1, 2, 3, 4, 5).forEach(System.out::println);
        System.out.println("-----------------------");
        IntStream.range(1, 10).forEach(System.out::println);
        System.out.println("-----------------------");
        IntStream.rangeClosed(1, 10).forEach(System.out::println);
        System.out.println("-----------------------");
        LongStream.of(10_000_000_000L, 20_000_000_000L, 30_000_000_000L).forEach(System.out::println);
        System.out.println("-----------------------");
        IntStream.rangeClosed(1, 10)
                .mapToObj(number -> "Number : " + number)
                .forEach(System.out::println);
    }

    @Test
    public void testOperations() {
        IntStream.rangeClosed(1, 100)
                .average()
                .ifPresent(System.out::println);
    }
}
