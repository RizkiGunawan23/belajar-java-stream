package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;

public class RetrievingOperationTest {
    @Test
    public void testLimit() {
        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()
                .limit(3)
                .forEach(System.out::println);
    }

    @Test
    public void testSkip() {
        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()
                .skip(2)
                .forEach(System.out::println);
    }

    @Test
    public void testTakeWhile() {
        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()

                // takeWhile hanya tersedia di Java >= 9
                // .takeWhile(name -> name.length <= 6)

                .forEach(System.out::println);
    }

    @Test
    public void testDropWhile() {
        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()

                // dropWhile hanya tersedia di Java >= 9
                // .dropWhile(name -> name.length <= 6)

                .forEach(System.out::println);
    }

    @Test
    public void testFindAny() {
        Optional<String> findAny = Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()
                .findAny();

        findAny.ifPresent(System.out::println);

        Optional<String> findFirst = Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus")
                .stream()
                .findFirst();

        findFirst.ifPresent(System.out::println);
    }
}
