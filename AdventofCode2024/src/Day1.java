import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1 {
    public static int[][] ReadDay1(){
        String fileName = "Day1_Data.txt";
        int lineCount = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                scanner.nextLine();
                lineCount++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }

        int[][] data = new int[2][lineCount];
        lineCount = 0;

        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\\s+");
                data[0][lineCount] = Integer.parseInt(parts[0]);
                data[1][lineCount] = Integer.parseInt(parts[1]);
                lineCount++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }
    public static int Day1A() {
        int[][] data = ReadDay1();
        int length = data[0].length;
        int[][] sorted = new int[2][length];
        for (int i = 0; i < length; i++) {
            int lowest0 = 100000;
            int lowest1 = 100000;
            int lowIndex0 = 0;
            int lowIndex1 = 0;
            for (int j = 0; j < length; j++) {
                if (data[0][j] < lowest0) {
                    lowest0 = data[0][j];
                    lowIndex0 = j;
                }
                if (data[1][j] < lowest1) {
                    lowest1 = data[1][j];
                    lowIndex1 = j;
                }
            }
            sorted[0][i] = lowest0;
            sorted[1][i] = lowest1;
            data[0][lowIndex0] = 100000;
            data[1][lowIndex1] = 100000;
        }
        int answer = 0;
        for (int i = 0; i < length; i++) {
            int distance = (sorted[0][i] - sorted[1][i]);
            if (distance > 0) {
                answer += distance;
            }
            else {
                answer -= distance;
            }
        }
        return answer;
    }

    public static int Day1B() {
        int[][] data = ReadDay1();
        int answer = 0;
        int length = data[0].length;
        for (int i = 0; i < length; i ++) {
            int A = data[0][i];
            int B = 0;
            for (int j = 0; j < length; j++) {
                if (data[1][j] == A) {
                    B ++;
                }
            }
            answer += (A*B);
        }
        return answer;
    }
}
