import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Vector;

public class Day5 {
    public static int Day5A() {
        int answer = 0;
        String fileName = "Day5_Data.txt";
        int[][] data = new int[100][100];
        try {
            Scanner scanner = new Scanner(new File(fileName));
            boolean readRules = true;
            String line;
            while(readRules){
                line = scanner.nextLine();
                if (line.isEmpty()) {
                    readRules = false;
                }
                else {
                    String[] parts = line.split("\\|");
                    data[Integer.parseInt(parts[0])][Integer.parseInt(parts[1])] = Integer.parseInt(parts[1]);
                }
            }
            while(scanner.hasNextLine()) {
                boolean invalid = false;
                line = scanner.nextLine();
                String[] parts = line.split(",");
                int[] intParts = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    intParts[i] = Integer.parseInt(parts[i]);
                }
                for (int i = 0; i < intParts.length; i++) {
                    int currVal = intParts[i];
                    Vector<Integer> restrictions = new Vector<>(0);
                    for (int k = 0; k < data[currVal].length; k++) {
                        if (data[currVal][k] != 0) {
                            restrictions.add(data[currVal][k]);
                        }
                    }
                    if (i > 0) {
                        for (int j = 0; j < i; j++) {
                            if (restrictions.contains(intParts[j])) {
                                invalid = true;
                                break;
                            }
                        }
                    }
                    if (invalid) {break;}
                }

                if (!invalid) {
                    answer += intParts[((intParts.length - 1) / 2)];
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }

        return answer;
    }

    public static int Day5B() {
        int answer = 0;
        String fileName = "Day5_Data.txt";
        ArrayList<ArrayList<Integer>> restrictions = new ArrayList<>(100);
        for (int i = 0; i < 100; i++) {
            restrictions.add(new ArrayList<>()); // Add a new inner list
        }
        try {
            Scanner scanner = new Scanner(new File(fileName));
            boolean readRules = true;
            while(readRules){
                String line = scanner.nextLine();
                if (line.isEmpty()) {
                    readRules = false;
                }
                else {
                    String[] parts = line.split("\\|");
                    int a = Integer.parseInt(parts[0]);
                    int b = Integer.parseInt(parts[1]);
                    restrictions.get(a).add(b);
                }
            }
            ArrayList<ArrayList<Integer>> invalidUpdates = new ArrayList<>();
            while(scanner.hasNextLine()) {
                boolean invalid = false;
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                int[] intParts = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    intParts[i] = Integer.parseInt(parts[i]);
                }
                for (int i = 0; i < intParts.length; i++) {
                    int currVal = intParts[i];
                    if (i > 0) {
                        for (int j = 0; j < i; j++) {
                            if (restrictions.get(currVal).contains(intParts[j])) {
                                invalid = true;
                                break;
                            }
                        }
                    }
                    if (invalid) {break;}
                }
                if (invalid) {
                    ArrayList<Integer> invalidParts = new ArrayList<>();
                    for (int i = 0; i < intParts.length; i++) {
                        invalidParts.add(intParts[i]);
                    }
                    invalidUpdates.add(invalidParts);
                }
            }

            for (int i = 0; i < invalidUpdates.size(); i++) {
                ArrayList<Integer> line = invalidUpdates.get(i);
                boolean invalid = true;
                while (invalid) {
                    boolean reset = false;
                    for (int currIndex = 0; currIndex < line.size(); currIndex++) {
                        int currVal = line.get(currIndex);
                        if (currIndex > 0) {
                            for (int invalidIndex = 0; invalidIndex < currIndex; invalidIndex++) {
                                if (restrictions.get(currVal).contains(line.get(invalidIndex))) {
                                    line.set(currIndex, line.set(invalidIndex, currVal));
                                    reset = true;
                                    break;
                                }
                            }
                        }
                        if (reset) {break;}
                    }
                    if (!reset) {
                        invalid = false;
                        answer += line.get((line.size()-1)/2);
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
