import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day8 {
    public static int Day8A() {
        ArrayList<ArrayList<Integer>> antennas = ReadDay8();
        int xLimit = antennas.getFirst().getFirst() - 1;
        int yLimit = antennas.getFirst().get(1) - 1;
        antennas.removeFirst();
        Set<List<Integer>> antiNodes = new HashSet<>();
        for (int i = 0; i < antennas.size(); i ++) {
            for (int j = 0; j < antennas.get(i).size(); j += 2) {
                int currY = antennas.get(i).get(j);
                int currX = antennas.get(i).get(j+1);
                for (int k = 0; k < antennas.get(i).size(); k += 2) {
                    if (k != j) {
                        int yDiff = antennas.get(i).get(k) - currY;
                        int xDiff = antennas.get(i).get(k+1) - currX;
                        int[] antiNode = {currY - yDiff, currX - xDiff};
                        if (antiNode[0] >= 0 && antiNode[0] <= yLimit && antiNode[1] >= 0 && antiNode[1] <= xLimit) {
                            antiNodes.add(Arrays.asList(antiNode[0], antiNode[1]));
                        }
                        antiNode = new int[]{antennas.get(i).get(k) + yDiff, antennas.get(i).get(k + 1) + xDiff};
                        if (antiNode[0] >= 0 && antiNode[0] <= yLimit && antiNode[1] >= 0 && antiNode[1] <= xLimit) {
                            antiNodes.add(Arrays.asList(antiNode[0], antiNode[1]));
                        }
                    }
                }
            }
        }
        return antiNodes.size();
    }

    public static int Day8B() {
        ArrayList<ArrayList<Integer>> antennas = ReadDay8();
        int xLimit = antennas.getFirst().getFirst() - 1;
        int yLimit = antennas.getFirst().get(1) - 1;
        antennas.removeFirst();
        Set<List<Integer>> antiNodes = new HashSet<>();
        for (int i = 0; i < antennas.size(); i ++) {
            for (int j = 0; j < antennas.get(i).size(); j += 2) {
                int currY = antennas.get(i).get(j);
                int currX = antennas.get(i).get(j+1);
                int[] currNode = {currY, currX};
                antiNodes.add(Arrays.asList(currNode[0], currNode[1]));
                for (int k = 0; k < antennas.get(i).size(); k += 2) {
                    if (k != j) {
                        boolean node1 = true;
                        boolean node2 = true;
                        int multiplier = 1;
                        while (node1 || node2) {
                            int yDiff = multiplier * (antennas.get(i).get(k) - currY);
                            int xDiff = multiplier * (antennas.get(i).get(k + 1) - currX);
                            int[] antiNode = {currY - yDiff, currX - xDiff};
                            if (antiNode[0] >= 0 && antiNode[0] <= yLimit && antiNode[1] >= 0 && antiNode[1] <= xLimit) {
                                antiNodes.add(Arrays.asList(antiNode[0], antiNode[1]));
                            } else {node1 = false;}
                            antiNode = new int[]{antennas.get(i).get(k) + yDiff, antennas.get(i).get(k + 1) + xDiff};
                            if (antiNode[0] >= 0 && antiNode[0] <= yLimit && antiNode[1] >= 0 && antiNode[1] <= xLimit) {
                                antiNodes.add(Arrays.asList(antiNode[0], antiNode[1]));
                            } else {node2 = false;}
                            multiplier++;
                        }
                    }
                }
            }
        }
        return antiNodes.size();
    }

    public static ArrayList<ArrayList<Integer>> ReadDay8() {
        String fileName = "Day8_Data.txt";
        ArrayList<String> chars = new ArrayList<>();
        ArrayList<ArrayList<Integer>> antennas = new ArrayList<>();
        int xLimit = 0;
        int yLimit = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("");
                yLimit++;
                if (parts.length > xLimit) {xLimit = parts.length;}
                for (int i = 0; i < parts.length; i++) {
                    if (!parts[i].equals(".") && !chars.contains(parts[i])) {
                        chars.add(parts[i]);
                    }
                }
            }
            ArrayList<Integer> limits = new ArrayList<>();
            limits.add(xLimit);
            limits.add(yLimit);
            antennas.add(limits);
            for (int i = 0; i < chars.size(); i++) {
                scanner = new Scanner(new File(fileName));
                int lineCount = 0;
                ArrayList<Integer> coords = new ArrayList<>();
                while(scanner.hasNextLine()){
                    String line = scanner.nextLine();
                    String[] parts = line.split("");
                    for (int j = 0; j < parts.length; j++) {
                        if (parts[j].equals(chars.get(i))) {
                            coords.add(lineCount);
                            coords.add(j);
                        }
                    }
                    lineCount++;
                }
                if (!coords.isEmpty()) {antennas.add(coords);}
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return antennas;
    }
}
