import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day4 {
    public static int Day4A() {
        char[][] data = ReadDay4();
        int answer = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                char currChar = data[i][j];
                if (currChar == 'X') {
                    try {
                        if (data[i+1][j-1] == 'M' && data[i+2][j-2] == 'A' && data[i+3][j-3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i+1][j] == 'M' && data[i+2][j] == 'A' && data[i+3][j] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i+1][j+1] == 'M' && data[i+2][j+2] == 'A' && data[i+3][j+3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i][j+1] == 'M' && data[i][j+2] == 'A' && data[i][j+3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i-1][j+1] == 'M' && data[i-2][j+2] == 'A' && data[i-3][j+3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i-1][j] == 'M' && data[i-2][j] == 'A' && data[i-3][j] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i-1][j-1] == 'M' && data[i-2][j-2] == 'A' && data[i-3][j-3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i][j-1] == 'M' && data[i][j-2] == 'A' && data[i][j-3] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                }
            }
        }

        return answer;
    }

    public static int Day4B() {
        char[][] data = ReadDay4();
        int answer = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                char currChar = data[i][j];
                if (currChar == 'A') {
                    try {
                        if (data[i+1][j-1] == 'M' && data[i+1][j+1] == 'S' && data[i-1][j+1] == 'S' && data[i-1][j-1] == 'M') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i+1][j-1] == 'M' && data[i+1][j+1] == 'M' && data[i-1][j+1] == 'S' && data[i-1][j-1] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i+1][j-1] == 'S' && data[i+1][j+1] == 'M' && data[i-1][j+1] == 'M' && data[i-1][j-1] == 'S') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                    try {
                        if (data[i+1][j-1] == 'S' && data[i+1][j+1] == 'S' && data[i-1][j+1] == 'M' && data[i-1][j-1] == 'M') {
                            answer ++;
                        }
                    } catch (ArrayIndexOutOfBoundsException ignored) {}
                }
            }
        }

        return answer;
    }

    public static char[][] ReadDay4() {
        String fileName = "Day4_Data.txt";
        int lineCount = 1;
        int width = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            String line = scanner.nextLine();
            width = line.length();
            while(scanner.hasNextLine()){
                scanner.nextLine();
                lineCount++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }

        char[][] data = new char[lineCount][width];

        try {
            Scanner scanner = new Scanner(new File(fileName));
            for (int i = 0; i < lineCount; i++) {
                String line = scanner.nextLine();
                for (int j = 0; j < line.length(); j++) {
                    data[i][j] = line.charAt(j);
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }
}
