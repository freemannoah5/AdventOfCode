package Day2;

import java.io.IOException;

public class Day2A {
    public static void main(String[] args) throws IOException {
        char[] data = Day2.ReadDay2();
        Robot robot = new Robot();

        for (char c : data) {
            robot.moveTo(c);
        }

        int answer = robot.getDistance();
        System.out.println("Answer: " + answer);
    }
}