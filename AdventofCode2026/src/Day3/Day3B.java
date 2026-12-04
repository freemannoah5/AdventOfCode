package Day3;

import java.io.IOException;

public class Day3B {
    public static void main(String[] args) throws IOException {
        char[][] data = Day3.ReadDay3();

        int height = data.length;
        int width = data[0].length;
        int answer = 0;

        for (int i = 0; i < height - 1; i++) {
            for (int j = 0; j < width - 1; j++) {
                if (data[i][j] == '#') {
                    answer += Day3.findSquares(i, j, data);
                    answer += Day3.findRotatedSquares(i, j, data);
                }
            }
        }

        System.out.println("Answer: " + answer);
    }
}