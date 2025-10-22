package rizki.gunawan.stream;

import java.util.Arrays;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class StreamPipelineTest {
    @Test
    public void testCreateStreamPipeline() {
        // Stream ini ibaratnya adalah sebuah aliran data.
        // Setiap data di stream akan diproses satu per satu sebelum lanjut ke elemen
        // berikutnya.
        // Contohnya, data Silent akan diproses filter, map, lalu forEach secara
        // langsung, karena memang true di bagian filter.
        // Data Rizki akan berhenti di bagian filter karena false, sehingga tidak lanjut
        // ke map dan forEach.

        // Ada operasi yang bersifat intermediate (filter, map) dan terminal (forEach).
        // Operasi intermediate akan mengembalikan stream lagi, sehingga bisa di-chain
        // terus.
        // Sedangkan operasi terminal akan mengembalikan void atau nilai lain, sehingga
        // menandai akhir dari stream pipeline.

        // Selain itu, operasi intermediate bersifat lazy, artinya tidak akan dieksekusi
        // sebelum ada operasi terminal.
        // Sehingga jika operasi terminal di-comment, maka tidak akan ada output apapun.
        Arrays.asList("Rizki", "Silent", "Gunawan", "Putra", "Pratama")
                .stream()
                .filter(name -> {
                    System.out.println("Filtering: " + name);
                    return name.length() > 5;
                })
                .map(name -> {
                    System.out.println("Mapping: " + name);
                    return name.toUpperCase();
                })
                .forEach(System.out::println);
    }

    @Test
    public void testMapOperation() {
        Arrays.asList("Rizki", "Silent", "Gunawan")
                .stream()
                .map(String::toUpperCase)
                .map(String::length)
                .forEach(System.out::println);
    }

    @Test
    public void testFlatMapOperation() {
        Arrays.asList("Rizki", "Silent", "Gunawan")
                .stream()
                .flatMap(name -> Stream.of(name.toLowerCase(), name.toUpperCase()))
                .flatMap(name -> Stream.of(name, name, name))
                .forEach(System.out::println);
    }
}