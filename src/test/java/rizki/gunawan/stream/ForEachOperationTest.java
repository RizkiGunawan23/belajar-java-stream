package rizki.gunawan.stream;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class ForEachOperationTest {
    @Test
    public void testPeek() {
        Arrays.asList("Rizki", "Silent", "Gunawan")
                .stream()
                // peek digunakan untuk melihat data di tengah aliran stream tanpa mengakhiri
                // aliran tersebut.
                .peek((name) -> System.out.println("Before uppercase: " + name))
                .map(String::toUpperCase)
                .peek((name) -> System.out.println("After uppercase: " + name))
                // jika memakai forEach, maka aliran stream akan berakhir.
                .forEach((name) -> System.out.println("Hello Mr. " + name));
    }
}
