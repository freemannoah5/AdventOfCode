import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day3 {
    public static char[][] ReadDay3() {
        String fileName = "Day3_Data.txt";
        int lineCount = 1;
        int colCount = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            String line = scanner.nextLine();
            char[] chars = line.toCharArray();
            colCount = chars.length;
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                lineCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }

        char[][] data = new char[lineCount][colCount];
        lineCount = 0;

        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                char[] chars = line.toCharArray();
                int i = 0;
                for (char chr:chars) {
                    data[lineCount][i] = chr;
                    i++;
                }
                lineCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }

    public static int Day3A() {
        int answer = 0;
        char[][] data = ReadDay3();
        for (int i = 0; i < data.length; i++) {
            int high = 0;
            for (int j = 0; j < data[i].length; j++) {
                for (int k = j+1; k < data[i].length; k++) {
                    int current = Integer.parseInt("" + data[i][j] + data[i][k]);
                    if (current > high) {high = current;}
                }
            }
            answer += high;
        }
        return answer;
    }

    public static int Day3B() {
        int answer = 0;
        return answer;
    }
}
