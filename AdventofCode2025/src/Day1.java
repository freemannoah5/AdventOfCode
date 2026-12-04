import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static java.lang.Math.abs;

public class Day1 {
    public static int[] ReadDay1() {
        String fileName = "Day1_Data.txt";
        int lineCount = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                lineCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }

        int[] data = new int[lineCount];
        lineCount = 0;

        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                char dir = line.charAt(0);
                int value = Integer.parseInt(line.substring(1));
                if (dir == 'L') {
                    value = -value;
                }
                data[lineCount] = value;
                lineCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }

    public static int Day1A() {
        int[] data = ReadDay1();
        int length = data.length;
        int answer = 0;
        int pos = 50;
        for (int i = 0; i < length; i++) {
            pos += data[i];
            pos = ((pos % 100) + 100) % 100;
            if (pos == 0) {
                answer++;
            }
        }
        return answer;
    }

    public static int Day1B() {
        int[] data = ReadDay1();
        int answer = 0;
        int pos = 50;
        for (int move: data) {
            for(int i = 0; i<abs(move); i++) {
                int add = move / abs(move);
                pos += add;
                pos = ((pos % 100) + 100) % 100;
                if (pos == 0) {answer++;}
            }
        }
        return answer;
    }
}