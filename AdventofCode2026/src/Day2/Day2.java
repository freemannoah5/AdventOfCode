package Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

// Shared bits between part A and B
public class Day2 {
    public static char[] ReadDay2() throws IOException {
        Path filePath = Path.of("src", "Day2", "Day2_Data.txt");

        return Files.readString(filePath).trim().toCharArray();
    }
}