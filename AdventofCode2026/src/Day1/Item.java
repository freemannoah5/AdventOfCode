package Day1;

public class Item {
    private final int ID;
    private int Count;

    public Item(int ID) {
        this.ID = ID;
        Count = 1;
    }

    public int getID() {return ID;}

    public int getCount() {return Count;}

    public void increment() {
        Count ++;
    }
}
