import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {
    public static int Day2A(){
        int answer = 0;
        String fileName = "Day2_Data.txt";
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("\\s+");
                int unsafe = 0;
                int increase = 0;
                int decrease = 0;
                for (int i = 0; i < parts.length-1; i++) {
                    int difference = Integer.parseInt(parts[i + 1]) - Integer.parseInt(parts[i]);
                    if (Math.abs(difference) <= 3 && difference != 0) {
                        if (difference > 0) {increase++;}
                        else {decrease++;}
                    }
                    else {unsafe ++;}
                }
                if ((increase != 0) && (decrease != 0)) {unsafe++;}
                if (unsafe == 0) {answer ++;}
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return answer;
    }

    public static int Day2B(){
        int answer = 0;
        String fileName = "Day2_Data.txt";
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("\\s+");
                for (int j = 0; j < parts.length + 1; j++) {
                    String[] newParts = new String[parts.length - 1];
                    int k = 0;
                    for (int i = 0; i < parts.length; i++) {
                        if (j == 0) {continue;}
                        if (j-1 != i) {newParts[k] = parts[i];}
                        else {k -= 1;}
                        k++;
                    }

                    boolean safe = true;
                    int increase = 0;
                    int decrease = 0;
                    if (j == 0) {
                        for (int i = 0; i < parts.length - 1; i++) {
                            int difference = Integer.parseInt(parts[i + 1]) - Integer.parseInt(parts[i]);
                            if (Math.abs(difference) <= 3 && difference != 0) {
                                if (difference > 0) {increase++;}
                                else {decrease++;}
                            }
                            else {safe = false;}
                        }
                    }
                    else {
                        for (int i = 0; i < newParts.length - 1; i++) {
                            int difference = Integer.parseInt(newParts[i + 1]) - Integer.parseInt(newParts[i]);
                            if (Math.abs(difference) <= 3 && difference != 0) {
                                if (difference > 0) {increase++;}
                                else {decrease++;}
                            }
                            else {safe = false;}
                        }
                    }
                    if ((increase != 0) && (decrease != 0)) {safe = false;}
                    if (safe) {
                        answer++;
                        break;
                    }
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return answer;
    }
}
