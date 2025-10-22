package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class CreateStreamTest {
    @Test
    public void testCreateEmtpyOrSingleStream() {
        Stream<String> emptyStream = Stream.empty();
        System.out.println("--- Empty Stream ---");
        emptyStream.forEach(System.out::println);

        Stream<String> oneStream = Stream.of("Rizki");
        System.out.println("--- Single Element Stream ---");
        oneStream.forEach(System.out::println);

        String data = "Hello";
        if (data != null) {
            System.out.println("--- Single Element Stream ---");
            Stream.of(data).forEach(System.out::println);
        }
        // This works in Java 9 and above
        // Stream<String> nullStream = Stream.ofNullable(data);
    }

    @Test
    public void testCreateStreamFromArray() {
        Stream<String> stringsStream = Stream.of("Rizki", "Silent", "Gunawan");
        System.out.println("--- Stream from Array ---");
        stringsStream.forEach(System.out::println);

        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5);
        System.out.println("--- Stream from Array ---");
        integerStream.forEach(System.out::println);

        Stream<String> stringArrayStream = Arrays.stream(new String[] { "Rizki", "Silent", "Gunawan" });
        System.out.println("--- Stream from Array ---");
        stringArrayStream.forEach(System.out::println);
    }

    @Test
    public void testCreateStreamFromCollection() {
        Collection<String> collection = Arrays.asList("Rizki", "Silent", "Gunawan");
        Stream<String> collectionStream = collection.stream();
        System.out.println("--- Stream from Collection ---");
        collectionStream.forEach(System.out::println);
    }
}
