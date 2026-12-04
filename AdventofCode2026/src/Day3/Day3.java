package Day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLOutput;

// Shared bits between part A and B
public class Day3 {
    public static char[][] ReadDay3() throws IOException {
        Path filePath = Path.of("src", "Day3", "Day3_Data.txt");

        return Files.readAllLines(filePath)
                .stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    public static int findSquares(int startX, int startY, char[][] data) {
        int squareCount = 0;
        int maxXIndex = data.length - 1;
        int maxYIndex = data[0].length - 1;
        int loops = Math.min(maxXIndex - startX, maxYIndex - startY);

        for (int i = 1; i < loops + 1; i++) {
            char cornerNE = data[startX][startY + i];
            char cornerSW = data[startX + i][startY];
            char cornerSE = data[startX + i][startY + i];

            if (cornerNE == '#' && cornerSW == '#' && cornerSE == '#') {squareCount++;}
        }

        return squareCount;
    }

    public static int findRotatedSquares(int startX, int startY, char[][] data) {
        int squareCount = 0;
        int maxXIndex = data.length - 1;
        int maxYIndex = data[0].length - 1;
        int leftXIndices = maxXIndex - startX - 1;
        int leftYIndices = Math.min(startY, leftXIndices + 1);

        if (maxXIndex - startX >= 2) { //Diagonal squares cannot exist in only two rows, don't check if start is in bottom two

            //Sweep left of startY including middle row
            if (leftYIndices != 0 && startY != maxYIndex) { //Don't sweep left if there's nothing to the left or right
                for (int x = startX + 1; x < startX + 1 + leftXIndices; x++) {
                    for (int y = startY - 1; y > startY - 1 - leftYIndices; y--) {
                        if (data[x][y] == '#') {
                            try {
                                int slopeX = x - startX;
                                int slopeY = startY - y;
                                char corner3 = data[x + slopeY][y + slopeX];
                                char corner4 = data[x + slopeY - slopeX][y + slopeX + slopeY];
                                if (corner3 == '#' && corner4 == '#') {
                                    squareCount++;
                                }
                            } catch (ArrayIndexOutOfBoundsException _) {}
                        }
                    }
                }
            }
        }

        return squareCount;
    }
}