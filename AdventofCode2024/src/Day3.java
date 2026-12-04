import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day3 {
    public static int Day3A() {
        int answer = 0;
        String fileName = "Day3_Data.txt";
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String currString = "";
                boolean writeA = true;
                String a = "";
                String b = "";
                int length = line.length();
                for (int i = 0; i < length; i++) {
                    char currChar = line.charAt(i);
                    if (Character.isDigit(currChar)) {
                        if (writeA) {a = a + currChar;}
                        else {b = b + currChar;}
                    }
                    else {currString = currString + currChar;}
                    if (isValidA(currString)) {
                        if (currString.length() == 5) {writeA = false;}
                        if (currString.length() == 6) {
                            answer += Integer.parseInt(a) * Integer.parseInt(b);
                            writeA = true;
                            currString = "";
                            a = "";
                            b = "";
                        }
                    }
                    else {
                        writeA = true;
                        currString = "";
                        a = "";
                        b = "";
                    }
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        return answer;
    }

    public static int Day3B() {
        int answer = 0;
        String fileName = "Day3_Data.txt";
        int doCount = 0;
        int dontCount = 0;
        int mulCount = 0;
        try {
            Scanner scanner = new Scanner(new File(fileName));
            int lineCount = 0;
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String currString = "";
                boolean writeA = true;
                boolean enabled = true;
                String a = "";
                String b = "";
                int length = line.length();
                for (int i = 0; i < length; i++) {
                    char currChar = line.charAt(i);
                    if (Character.isDigit(currChar)) {
                        if (writeA) {a = a + currChar;}
                        else {b = b + currChar;}
                    }
                    else {currString = currString + currChar;}
                    if (isValidB(currString)) {
                        if (currString.equals("do()")) {
                            doCount ++;
                            enabled = true;
                            currString = "";
                        }
                        if(currString.equals("don't()")) {
                            dontCount ++;
                            enabled = false;
                            currString = "";
                        }
                        if (currString.equals("mul(,")) {writeA = false;}
                        if (currString.equals("mul(,)")) {
                            if (enabled) {
                                answer += Integer.parseInt(a) * Integer.parseInt(b);
                                mulCount++;
                            }
                            writeA = true;
                            currString = "";
                            a = "";
                            b = "";
                        }
                    }
                    else {
                        writeA = true;
                        currString = "";
                        a = "";
                        b = "";
                    }
                }
                lineCount ++;
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + fileName);
        }
        System.out.println("Do's: " + doCount);
        System.out.println("Don'ts: " + dontCount);
        System.out.println("Mul's: " + mulCount);
        return answer;
    }

    public static boolean isValidA(String currString) {
        int length = currString.length();
        switch (length) {
            case 0:
                return true;
            case 1:
                if (currString.equals("m")) {return true;}
                break;
            case 2:
                if (currString.equals("mu")) {return true;}
                break;
            case 3:
                if (currString.equals("mul")) {return true;}
                break;
            case 4:
                if (currString.equals("mul(")) {return true;}
                break;
            case 5:
                if (currString.equals("mul(,")) {return true;}
                break;
            case 6:
                if (currString.equals("mul(,)")) {return true;}
                break;
        }
        return false;
    }

    public static boolean isValidB(String currString) {
        int length = currString.length();
        switch (length) {
            case 0:
                return true;
            case 1:
                if (currString.equals("m") || currString.equals("d")) {return true;}
                break;
            case 2:
                if (currString.equals("mu") || currString.equals("do")) {return true;}
                break;
            case 3:
                if (currString.equals("mul") || currString.equals("do(") || currString.equals("don")) {return true;}
                break;
            case 4:
                if (currString.equals("mul(") || currString.equals("do()") || currString.equals("don'")) {return true;}
                break;
            case 5:
                if (currString.equals("mul(,") || currString.equals("don't")) {return true;}
                break;
            case 6:
                if (currString.equals("mul(,)") || currString.equals("don't(")) {return true;}
                break;
            case 7:
                if (currString.equals("don't()")) {return true;}
                break;
        }
        return false;
    }
}
