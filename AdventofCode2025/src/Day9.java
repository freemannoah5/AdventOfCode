import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day9 {
    public static long Day9A() {
        ArrayList<String> data = ReadDay9();
        long answer = 0;
        int indexer = 0;
        int backIndexer = 0;
        boolean running = true;
        while (running) {
            backIndexer = data.size();
            if (data.get(indexer).equals(".")) {
                String charToSwap = ".";
                while (charToSwap.equals(".")) {
                    backIndexer--;
                    charToSwap = data.get(backIndexer);
                    if (indexer == backIndexer) {running = false;}
                }
                if (running) {
                    data.set(indexer, data.set(backIndexer, "."));
                }
            }
            indexer++;
        }

        for (int i = 0; i < backIndexer + 1; i++) {
            answer += i * Long.parseLong(data.get(i));
        }

        return answer;
    }


    public static ArrayList<String> ReadDay9() {
        String fileName = "Day9_Data.txt";
        ArrayList<String> data = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File(fileName));
                String line = scanner.nextLine();
                String[] parts = line.split("");
                for (int i = 0; i < parts.length; i+=2) {
                    int full = Integer.parseInt(parts[i]);
                    for (int j = 0; j < full; j++) {
                        data.add(String.valueOf(i/2));
                    }
                    if (i+1 < parts.length) {
                        int empty = Integer.parseInt(parts[i + 1]);
                        for (int j = 0; j < empty; j++) {
                            data.add(".");
                        }
                    }
                }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return data;
    }
}
