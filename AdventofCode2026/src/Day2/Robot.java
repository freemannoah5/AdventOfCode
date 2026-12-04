package Day2;

public class Robot {
    private int distance;
    private char location;

    public Robot() {
        distance = 0;
        location = 'r';
    }

    public int getDistance() {return distance;}

    public void moveTo(char destination) {
        do {
            move();
        } while (location != destination);
    }

    private void move() {
        if (location == 'r') {
            location = 'o';
        } else if (location == 'o') {
            location = 'y';
        } else if (location == 'y') {
            location = 'g';
        } else if (location == 'g') {
            location = 'b';
        } else if (location == 'b') {
            location = 'v';
        } else if (location == 'v') {
            location = 'r';
        } else {
            return;
        }

        distance++;
    }
}
