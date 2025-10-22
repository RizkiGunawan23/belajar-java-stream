package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class FilteringOperationTest {
    @Test
    public void testFilterAndDistinct() {
        List<String> names = Arrays.asList("Rizki", "Silent", "Gunawan", "Nugraha", "Silent", "Xyrus");

        names.stream().filter(name -> name.length() > 5)
                .forEach(System.out::println);

        System.out.println("----------------------------");

        names.stream().distinct()
                .forEach(System.out::println);

        System.out.println("----------------------------");

        Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);

        System.out.println("----------------------------");

        Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .filter(number -> number % 2 != 0)
                .forEach(System.out::println);
    }
}