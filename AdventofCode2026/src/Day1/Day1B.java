package Day1;

import java.io.IOException;

public class Day1B {
    public static void main(String[] args) throws IOException {
        int[] data = Day1.ReadDay1();
        Sorter sorter = new Sorter();

        for (int i : data) {
            sorter.processItem(i);
        }

        int answer = sorter.getLowCountResult();
        System.out.println("Answer: " + answer);
    }
}