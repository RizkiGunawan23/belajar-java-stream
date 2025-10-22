package rizki.gunawan.stream;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

public class ParallelStreamTest {
    @Test
    public void testSequential() {
        IntStream.rangeClosed(1, 100_000)
                .forEach(number -> System.out
                        .println("Thread: " + Thread.currentThread().getName() + ", Number: " + number));
    }

    @Test
    public void testParallel() {
        IntStream.rangeClosed(1, 100_000)
                .parallel()
                .forEach(number -> System.out
                        .println("Thread: " + Thread.currentThread().getName() + ", Number: " + number));
    }
}
