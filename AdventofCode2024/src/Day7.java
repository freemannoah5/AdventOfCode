import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day7 {
    public static long Day7A() {
        long answer = 0;
        String fileName = "Day7_Data.txt";
        ArrayList<ArrayList<Character>> data = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(":");
                long testValue = Long.parseLong(parts[0]);
                parts = parts[1].split("\\s+");
                ArrayList<Integer> nums = new ArrayList<>();
                for (int i = 0; i < parts.length - 1; i++) {nums.add(Integer.parseInt(parts[i + 1]));}
                ArrayList<Integer> commander = new ArrayList<>();
                for (int i = 0; i < nums.size() - 1; i++) {commander.add(0);}
                int operatorCount = 2;
                int runs = (int) Math.pow(operatorCount,commander.size());
                for (int i = 0; i < runs; i++) {
                    long total = nums.getFirst();
                    for (int j = 0; j < commander.size(); j++) {
                        int currVal = nums.get(j + 1);
                        if (commander.get(j) == 0) {
                            total *= currVal;
                        } else {
                            total += currVal;
                        }
                    }
                    if (total == testValue) {
                        answer += total;
                        break;
                    }
                    int currNum = commander.getLast() + 1;
                    commander.set(commander.size() - 1, currNum);
                    for (int j = commander.size() - 1; j >= 0; j--) {
                        currNum = commander.get(j);
                        if (currNum > operatorCount - 1 && j > 0) {
                            commander.set(j, 0);
                            currNum = commander.get(j - 1) + 1;
                            commander.set(j - 1, currNum);
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return answer;
    }

    public static long Day7B() {
        long answer = 0;
        String fileName = "Day7_Data.txt";
        ArrayList<ArrayList<Character>> data = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(":");
                long testValue = Long.parseLong(parts[0]);
                parts = parts[1].split("\\s+");
                ArrayList<Integer> nums = new ArrayList<>();
                for (int i = 0; i < parts.length - 1; i++) {nums.add(Integer.parseInt(parts[i + 1]));}
                ArrayList<Integer> commander = new ArrayList<>();
                for (int i = 0; i < nums.size() - 1; i++) {commander.add(0);}
                int operatorCount = 3;
                int runs = (int) Math.pow(operatorCount,commander.size());
                for (int i = 0; i < runs; i++) {
                    long total = nums.getFirst();
                    for (int j = 0; j < commander.size(); j++) {
                        int currVal = nums.get(j + 1);
                        if (commander.get(j) == 0) {
                            total *= currVal;
                        } else if (commander.get(j) == 1) {
                            total += currVal;
                        } else {
                            String value = String.valueOf(total) + parts[j + 2];
                            total = Long.parseLong(value);
                        }
                    }
                    if (total == testValue) {
                        answer += total;
                        break;
                    }
                    int currNum = commander.getLast() + 1;
                    commander.set(commander.size() - 1, currNum);
                    for (int j = commander.size() - 1; j >= 0; j--) {
                        currNum = commander.get(j);
                        if (currNum > operatorCount - 1 && j > 0) {
                            commander.set(j, 0);
                            currNum = commander.get(j - 1) + 1;
                            commander.set(j - 1, currNum);
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return answer;
    }
}
