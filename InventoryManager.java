

package dataproject;


import java.util.HashMap;
import java.util.Map;

public class InventoryManager {
    private Map<String, Integer> stock;

    public InventoryManager() {
        stock = new HashMap<>();
        // Initialize some items
        stock.put("item1", 10);
        stock.put("item2", 5);
        stock.put("item3", 0);
    }

    public void addItem(String itemId, int quantity) {
        stock.put(itemId, quantity);
    }
    public boolean check(String itemId, int quantity) {
        return stock.containsKey(itemId) && stock.get(itemId) >= quantity;
    }

    public void update(String itemId, int quantity) {
        if (stock.containsKey(itemId)) {
            stock.put(itemId, stock.get(itemId) - quantity);
        }
    }

   
}