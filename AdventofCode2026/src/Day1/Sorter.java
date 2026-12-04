package Day1;

import java.util.*;

public class Sorter {
    private final HashMap<Integer, Item> itemMap = new HashMap<>();

    public void processItem(int ID) {
        if (itemMap.containsKey(ID)) {
            itemMap.get(ID).increment();
        } else {
            itemMap.put(ID, new Item(ID));
        }
    }

    public int getHighCountResult() {
        List<Item> sortedItems = new ArrayList<>(itemMap.values());

        sortedItems.sort(Comparator.comparingInt(Item::getCount).reversed());

        return sortedItems.getFirst().getID() * sortedItems.get(1).getID() * sortedItems.get(2).getID();
    }

    public int getLowCountResult() {
        List<Item> sortedItems = new ArrayList<>(itemMap.values());

        sortedItems.sort(Comparator.comparingInt(Item::getCount));

        return sortedItems.getFirst().getID() * sortedItems.get(1).getID() * sortedItems.get(2).getID();
    }
}
