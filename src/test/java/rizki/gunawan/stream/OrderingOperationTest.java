package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.Comparator;
import org.junit.jupiter.api.Test;

public class OrderingOperationTest {
    @Test
    public void testSorted() {
        System.out.println("=== Sorted ===");
        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus").stream()
                .sorted()
                .forEach(System.out::println);
    }

    @Test
    public void testSortedWithComparator() {
        System.out.println("=== Sorted with Comparator ===");
        Comparator<String> reverseOrderComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o2.compareTo(o1);
            }
        };

        Arrays.asList("Rizki", "Silent", "Gunawan", "Albert", "Xyrus").stream()
                .sorted(reverseOrderComparator)
                .forEach(System.out::println);
    }
}
