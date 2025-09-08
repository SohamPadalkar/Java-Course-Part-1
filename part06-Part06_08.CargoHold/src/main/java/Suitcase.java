
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Vilas
 */
public class Suitcase {

    private ArrayList<Item> items; // No need to initialize here
    private int maxWeight;
    private int currentWeight; // Renamed for clarity, starts at 0

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new ArrayList<>(); // Initialize in the constructor
        this.currentWeight = 0; // Explicitly start at 0
    }

    public void addItem(Item item) {
        // Check if the new item's weight plus the current weight is within the limit
        if ((item.getWeight() + this.currentWeight) <= this.maxWeight) {
            // If it fits, add the item to the list
            this.items.add(item);
            // AND update the current weight
            this.currentWeight += item.getWeight();
        }
    }

    public String toString() {
        // Use the correctly maintained currentWeight variable
        if (items.isEmpty()) {
            return "no items (0 kg)";
        }

        if (items.size() == 1) {
            return "1 item (" + this.currentWeight + " kg)";
        }

        return items.size() + " items (" + this.currentWeight + " kg)";
    }

    public void printItems() {

        for (Item i : items) {
            System.out.println(i);
        }
    }

    public int totalWeight() {
        return this.currentWeight;
    }

    public Item heaviestItem() {
        if (this.items.isEmpty()) {
            return null;
        }

        Item heaviestSoFar = this.items.get(0);

        for (Item item : this.items) {
            if (item.getWeight() > heaviestSoFar.getWeight()) {
                heaviestSoFar = item;
            }
        }

        return heaviestSoFar;
    }
}
