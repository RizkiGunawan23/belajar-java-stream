package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class ParallelStreamTest {
    @Test
    public void testSequential() {
        IntStream.rangeClosed(1, 1_000_000)
                .forEach(number -> System.out
                        .println("Thread: " + Thread.currentThread().getName() + ", Number: " + number));
    }

    @Test
    public void testParallel() {
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .parallel()
                .forEach(number -> System.out
                        .println("Thread: " + Thread.currentThread().getName() + ", Number: " + number));
    }
}
