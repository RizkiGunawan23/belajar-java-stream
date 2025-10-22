package rizki.gunawan.stream;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class CollectorsTest {
    Stream<String> getStream() {
        return Stream.of("Rizki", "Gunawan", "Java", "Stream", "Collector");
    }

    @Test
    public void testCollection() {
        Set<String> setString = getStream().collect(Collectors.toSet());
        setString.forEach(System.out::println);

        System.out.println("=====================");

        // Unmodifiable Set (Java 10+)
        // Set<String> immutableSetString =
        // getStream().collect(Collectors.toUnmodifiableSet());
        // setString.forEach(System.out::println);
        // System.out.println("=====================");

        List<String> listString = getStream().collect(Collectors.toList());
        listString.forEach(System.out::println);

        System.out.println("=====================");

        // Unmodifiable List (Java 10+)
        // List<String> immutableListString =
        // getStream().collect(Collectors.toUnmodifiableList());
        // setString.forEach(System.out::println);
        // System.out.println("=====================");
    }

    @Test
    public void testMap() {
        Map<String, Integer> mapString = getStream().collect(Collectors.toMap(name -> name, name -> name.length()));
        mapString.forEach((key, value) -> System.out.println("Key: " + key + ", Value: " + value));
    }

    @Test
    public void testCollectorsGroupingBy() {
        Map<String, List<Integer>> groupNumbers = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .collect(Collectors.groupingBy(number -> number % 2 == 0 ? "evenNumber" : "oddNumber"));

        groupNumbers.forEach((key, mapValue) -> {
            System.out.println("Key: " + key);
            mapValue.forEach(listValue -> System.out.println("   " + listValue));
        });
    }

    @Test
    public void testCollectorsPartitioningBy() {
        Map<Boolean, List<Integer>> groupNumbers = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .collect(Collectors.partitioningBy(number -> number > 5));

        groupNumbers.forEach((key, mapValue) -> {
            System.out.println("Key: " + key);
            mapValue.forEach(listValue -> System.out.println("   " + listValue));
        });
    }
}
