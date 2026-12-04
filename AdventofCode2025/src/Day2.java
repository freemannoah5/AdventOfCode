import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class Day2 {
    public static long[][] ReadDay2() {
        String fileName = "Day2_Data.txt";
        long[][] data = null;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            data = new long[parts.length][2];
            int row = 0;
            for (String part:parts) {
                String[] subparts = part.split("-");
                data[row][0] = Long.parseLong(subparts[0]);
                data[row][1] = Long.parseLong(subparts[1]);
                row++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }
    public static long Day2A(){
        long[][] data = ReadDay2();
        long answer = 0;
        for (int i = 0; i < data.length; i++) {
            long current = data[i][0];
            long high = data[i][1];
            while (current <= high) {
                String numString = String.valueOf(current);
                if (numString.length() > 1 & numString.length()%2 == 0) {
                    long halfOne = Long.parseLong(numString.substring(0, numString.length() / 2));
                    long halfTwo = Long.parseLong(numString.substring(numString.length() / 2));
                    if (halfOne == halfTwo) {
                        answer += current;
                    }
                }
                current++;
            }

        }
        return answer;
    }

    public static long Day2B() {
        long[][] data = ReadDay2();
        long answer = 0;
        for (int i = 0; i < data.length; i++) {
            long current = data[i][0];
            long high = data[i][1];
            while (current <= high) {
                String numString = String.valueOf(current);
                if (numString.length() > 1) {
                    char first = numString.charAt(0);
                    boolean allSame = true;
                    for (int j = 1; j < numString.length(); j++) {
                        if (numString.charAt(j) != first) {
                            allSame = false;
                            break;
                        }
                    }
                    if (allSame) {
                        answer += current;
                        current++;
                        continue;
                    }
                }
                if (numString.length() > 1 & numString.length() % 2 == 0) { // 2-4-6-8-10
                    long halfOne = Long.parseLong(numString.substring(0, numString.length() / 2));
                    long halfTwo = Long.parseLong(numString.substring(numString.length() / 2));
                    if (halfOne == halfTwo) {
                        answer += current;
                        current++;
                        continue;
                    }
                }
                if (numString.length() > 3 & numString.length() % 3 == 0) {// 6-9
                    long partOne = Long.parseLong(numString.substring(0, numString.length() / 3));
                    long partTwo = Long.parseLong(numString.substring(numString.length() / 3, (2*numString.length()) / 3));
                    long partThree = Long.parseLong(numString.substring((2*numString.length()) / 3));
                    if (partOne == partTwo & partTwo == partThree) {
                        answer += current;
                    }
                }
                if (numString.length() == 8) {// 8
                    long partOne = Long.parseLong(numString.substring(0, numString.length() / 4));
                    long partTwo = Long.parseLong(numString.substring(numString.length() / 4, numString.length() / 2));
                    long partThree = Long.parseLong(numString.substring(numString.length() / 2, (3*numString.length()) / 4));
                    long partFour = Long.parseLong(numString.substring((3*numString.length()) / 4));
                    if (partOne == partTwo & partTwo == partThree & partThree == partFour) {
                        answer += current;
                    }
                }
                if (numString.length() == 10) {// 10
                    long partOne = Long.parseLong(numString.substring(0, numString.length() / 5));
                    long partTwo = Long.parseLong(numString.substring(numString.length() / 5, (2*numString.length()) / 5));
                    long partThree = Long.parseLong(numString.substring((2*numString.length()) / 5, (3*numString.length()) / 5));
                    long partFour = Long.parseLong(numString.substring((3*numString.length()) / 5, (4*numString.length()) / 5));
                    long partFive = Long.parseLong(numString.substring((4*numString.length()) / 5));
                    if (partOne == partTwo & partTwo == partThree & partThree == partFour & partFour == partFive) {
                        answer += current;
                    }
                }
                current++;
            }
        }
        return answer;
    }
}
