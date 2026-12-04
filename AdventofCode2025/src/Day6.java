import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Vector;

public class Day6 {

    public static int Day6A() {
        int answer = 0;
        String fileName = "Day6_Data.txt";
        ArrayList<ArrayList<Character>> data = new ArrayList<>();
        int lineCount = 0;
        int width = 0;
        int guardX = 0;
        int guardY = 0;
        int direction = 1;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                if (line.length() > width) {width = line.length();}
                String[] parts = line.split("");
                ArrayList<Character> charLine = new ArrayList<>();
                for (int i = 0; i < parts.length; i++) {
                    if (parts[i].equals(".")) {charLine.add('.');}
                    if (parts[i].equals("#")) {charLine.add('#');}
                    if (parts[i].equals("^")) {
                        charLine.add('^');
                        guardX = i;
                        guardY = lineCount;
                    }
                }
                data.add(charLine);
                lineCount++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        boolean inBounds = true;
        while (inBounds) {
            if ((guardX == 0 && direction ==2) || (guardY == 0 && direction == 1) || (guardX == width-1 && direction == 0) || (guardY == lineCount-1 && direction == 3)) {inBounds = false;}
            if (!data.get(guardY).get(guardX).equals('X')) {
                data.get(guardY).set(guardX, 'X');
                answer ++;
            }
            if (direction == 0 && inBounds) {
                if (data.get(guardY).get(guardX+1).equals('#')) {direction = 3;}
                else {guardX ++;}
            }
            if (direction == 1 && inBounds) {
                if (data.get(guardY-1).get(guardX).equals('#')) {direction = 0;}
                else {guardY --;}
            }
            if (direction == 2 && inBounds) {
                if (data.get(guardY).get(guardX-1).equals('#')) {direction = 1;}
                else {guardX --;}
            }
            if (direction == 3 && inBounds) {
                if (data.get(guardY+1).get(guardX).equals('#')) {direction = 2;}
                else {guardY ++;}
            }

        }
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).size(); j++) {
                System.out.print(data.get(i).get(j));
            }
            System.out.println();
        }
        return answer;
    }

    public static int Day6B() {
        int answer = 0;
        String fileName = "Day6_Data.txt";
        ArrayList<ArrayList<Character>> data = new ArrayList<>();
        int lineCount = 0;
        int width = 0;
        int guardStartX = 0;
        int guardStartY = 0;
        int direction = 1;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                if (line.length() > width) {width = line.length();}
                String[] parts = line.split("");
                ArrayList<Character> charLine = new ArrayList<>();
                for (int i = 0; i < parts.length; i++) {
                    if (parts[i].equals(".")) {charLine.add('.');}
                    if (parts[i].equals("#")) {charLine.add('#');}
                    if (parts[i].equals("^")) {
                        charLine.add('^');
                        guardStartX = i;
                        guardStartY = lineCount;
                    }
                }
                data.add(charLine);
                lineCount++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        int guardX = guardStartX;
        int guardY = guardStartY;
        ArrayList<ArrayList<Integer>> obstacles = new ArrayList<>();
        int obstacleX = 0;
        int obstacleY = 0;
        boolean inBounds = true;
        while (inBounds) {
            int testGuardX = guardStartX;
            int testGuardY = guardStartY;
            int testDirection = 1;
            ArrayList<ArrayList<Character>> testData = new ArrayList<>();
            for (int i = 0; i < data.size(); i++) {
                ArrayList<Character> row = new ArrayList<>(data.get(i));
                testData.add(row);
            }
            if ((guardX == 0 && direction ==2) || (guardY == 0 && direction == 1) || (guardX == width-1 && direction == 0) || (guardY == lineCount-1 && direction == 3)) {inBounds = false;}
            if (data.get(guardY).get(guardX).equals('.') || data.get(guardY).get(guardX).equals('^')) {data.get(guardY).set(guardX, '1');}
            else {
                char testChar = data.get(guardY).get(guardX);
                if (Character.isDigit(testChar)) {
                    int testInt = testChar - '0';
                    testInt ++;
                    testChar = Character.forDigit(testInt,10);
                    data.get(guardY).set(guardX, testChar);
                }
            }
            if (direction == 0 && inBounds) {
                if (data.get(guardY).get(guardX+1).equals('#')) {direction = 3;}
                else {
                    testData.get(guardY).set(guardX+1, '#');
                    obstacleY = guardY;
                    obstacleX = guardX + 1;
                    guardX ++;
                }
            }
            if (direction == 1 && inBounds) {
                if (data.get(guardY-1).get(guardX).equals('#')) {direction = 0;}
                else {
                    testData.get(guardY-1).set(guardX, '#');
                    obstacleY = guardY - 1;
                    obstacleX = guardX;
                    guardY --;
                }
            }
            if (direction == 2 && inBounds) {
                if (data.get(guardY).get(guardX-1).equals('#')) {direction = 1;}
                else {
                    testData.get(guardY).set(guardX-1, '#');
                    obstacleY = guardY;
                    obstacleX = guardX - 1;
                    guardX --;
                }
            }
            if (direction == 3 && inBounds) {
                if (data.get(guardY+1).get(guardX).equals('#')) {direction = 2;}
                else {
                    testData.get(guardY+1).set(guardX, '#');
                    obstacleY = guardY + 1;
                    obstacleX = guardX;
                    guardY ++;
                }
            }

            boolean inBounds2 = true;
            boolean noLoop = true;
            while (inBounds2 && noLoop) {
                if ((testGuardX == 0 && testDirection == 2) || (testGuardY == 0 && testDirection == 1) || (testGuardX == width-1 && testDirection == 0) || (testGuardY == lineCount-1 && testDirection == 3)) {inBounds2 = false;}
                if (testData.get(testGuardY).get(testGuardX).equals('.') || testData.get(testGuardY).get(testGuardX).equals('^')) {testData.get(testGuardY).set(testGuardX, '1');}
                else {
                    char testChar = testData.get(testGuardY).get(testGuardX);
                    if (Character.isDigit(testChar)) {
                        int testInt = testChar - '0';
                        testInt ++;
                        testChar = Character.forDigit(testInt,10);
                        if (testInt > 8) {
                            noLoop = false;
                            ArrayList<Integer> newObstacle = new ArrayList<>();
                            newObstacle.add(obstacleY);
                            newObstacle.add(obstacleX);
                            if (!obstacles.contains(newObstacle)) {obstacles.add(newObstacle);}
                        }
                        testData.get(testGuardY).set(testGuardX, testChar);
                    }
                }
                if (testDirection == 0 && inBounds2) {
                    if (testData.get(testGuardY).get(testGuardX+1).equals('#')) {testDirection = 3;}
                    else {testGuardX ++;}
                }
                if (testDirection == 1 && inBounds2) {
                    if (testData.get(testGuardY-1).get(testGuardX).equals('#')) {testDirection = 0;}
                    else {testGuardY --;}
                }
                if (testDirection == 2 && inBounds2) {
                    if (testData.get(testGuardY).get(testGuardX-1).equals('#')) {testDirection = 1;}
                    else {testGuardX --;}
                }
                if (testDirection == 3 && inBounds2) {
                    if (testData.get(testGuardY+1).get(testGuardX).equals('#')) {testDirection = 2;}
                    else {testGuardY ++;}
                }

            }
        }
        answer = obstacles.size();
        return answer;
    }
}
