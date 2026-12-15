
import java.util.*;

class Item {
    String code;
    String name;
    double price;
    int quantity;

    Item(String code, String name, double price, int quantity) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return String.format(
            "%-10s %-15s %-10.2f %-10d",
            code, name, price, quantity
        );
    }
}

public class InventoryManagement {

    static HashMap<String, Item> inventory = new HashMap<>();

    static void displayItems(List<Item> items) {
        System.out.printf("%-10s %-15s %-10s %-10s%n",
                "Code", "Name", "Price", "Quantity");

        for (Item item : items) {
            System.out.println(item);
        }
    }

    static void sortByName() {
        List<Item> items = new ArrayList<>(inventory.values());
        items.sort(Comparator.comparing(i -> i.name));
        System.out.println("\nSorted by Name:");
        displayItems(items);
    }

    static void sortByPrice() {
        List<Item> items = new ArrayList<>(inventory.values());
        items.sort(Comparator.comparingDouble(i -> i.price));
        System.out.println("\nSorted by Price:");
        displayItems(items);
    }

    static void sortByQuantity() {
        List<Item> items = new ArrayList<>(inventory.values());
        items.sort(Comparator.comparingInt(i -> i.quantity));
        System.out.println("\nSorted by Quantity:");
        displayItems(items);
    }

    static void lowStockReport() {
        System.out.println("\nLow Stock Report:");

        for (Item item : inventory.values()) {
            if (item.quantity < 5) {
                System.out.println(item);
            }
        }
    }

    public static void main(String[] args) {

        inventory.put("P101", new Item("P101", "Laptop", 45000, 10));
        inventory.put("P102", new Item("P102", "Mouse", 500, 3));
        inventory.put("P103", new Item("P103", "Keyboard", 1200, 7));
        inventory.put("P104", new Item("P104", "Monitor", 12000, 2));
        inventory.put("P105", new Item("P105", "Headphone", 1500, 4));

        System.out.println("INVENTORY MANAGEMENT SYSTEM");

        System.out.println("\nAll Inventory Items:");
        displayItems(new ArrayList<>(inventory.values()));

        sortByName();
        sortByPrice();
        sortByQuantity();

        lowStockReport();
    }
}
