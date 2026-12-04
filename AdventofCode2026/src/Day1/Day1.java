package Day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

// Shared bits between part A and B
public class Day1 {
    public static int[] ReadDay1() throws IOException {
        Path filePath = Path.of("src", "Day1", "Day1_Data.txt");

        try(Stream<String> lines = Files.lines(filePath)) {
            return lines
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .toArray();
        }
    }
}