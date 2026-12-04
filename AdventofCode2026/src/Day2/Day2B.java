package Day2;

import java.io.IOException;
import java.lang.reflect.Array;

public class Day2B {
    public static void main(String[] args) throws IOException {
        char[] data = Day2.ReadDay2();
        Robot robot = new Robot();

        char[] modData = rearrange(data);

        for (char c : modData) {
            robot.moveTo(c);
        }

        int answer = robot.getDistance();
        System.out.println("Answer: " + answer);
    }

    private static char[] rearrange(char[] input) {
        int[] counts = {0,0,0,0,0,0};
        /*
        0 - r
        1 - v
        2 - b
        3 - g
        4 - y
        5 - o
         */
        for (char c : input) {
            if (c == 'r') {
                counts[0]++;
            } else if (c == 'v') {
                counts[1]++;
            } else if (c == 'b') {
                counts[2]++;
            } else if (c == 'g') {
                counts[3]++;
            } else if (c == 'y') {
                counts[4]++;
            } else if (c == 'o') {
                counts[5]++;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.repeat('r', counts[0]);
        sb.repeat('v', counts[1]);
        sb.repeat('b', counts[2]);
        sb.repeat('g', counts[3]);
        sb.repeat('y', counts[4]);
        sb.repeat('o', counts[5]);

        return sb.toString().toCharArray();
    }
}