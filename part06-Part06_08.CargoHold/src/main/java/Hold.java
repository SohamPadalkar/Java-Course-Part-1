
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
public class Hold {

    private ArrayList<Suitcase> suitcases;
    private int maxWeight;
    private int currentWeight;

    public Hold(int maxWeight) {
        this.maxWeight = maxWeight;
        this.suitcases = new ArrayList<>();
        this.currentWeight = 0;
    }

    public void addSuitcase(Suitcase suitcase) {
        // We use the suitcase's totalWeight() method to check if it fits.
        if ((suitcase.totalWeight() + this.currentWeight) <= this.maxWeight) {
            this.suitcases.add(suitcase);
            this.currentWeight += suitcase.totalWeight();
        }
    }

    public void printItems() {
        // This is the elegant part: the Hold tells each suitcase to print its own items.
        for (Suitcase suitcase : this.suitcases) {
            suitcase.printItems();
        }
    }

    @Override
    public String toString() {
        if (this.suitcases.isEmpty()) {
            return "no suitcases (0 kg)";
        }

        if (this.suitcases.size() == 1) {
            return "1 suitcase (" + this.currentWeight + " kg)";
        }

        return this.suitcases.size() + " suitcases (" + this.currentWeight + " kg)";
    }
}
