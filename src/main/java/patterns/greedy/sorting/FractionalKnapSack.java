package patterns.greedy.sorting;

import java.util.Arrays;

public class FractionalKnapSack {

    static class Item {
        int value;
        int weight;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    public double fractionalKnapsack(int W, int[] weight, int[] value, int n){

        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(value[i], weight[i]);
        }

        // Sort items by value-to-weight ratio in descending order
        //	Value	Weight	Value-to-Weight Ratio
        //   60	    10	  6.0
        //   100	20	  5.0
        //   120	30	  4.0
        //The Sorting (The "Greedy" Choice)You sort the items in descending order based on the ratio.
        // Item 1: $60/10 = 6.0$Item 2: $100/20 = 5.0$Item 3: $120/30 = 4.0$
        // Sorting ensures that as we iterate through the list,
        // we are always looking at the best possible option remaining.
        Arrays.sort(items, (a, b) -> Double.compare(b.value / (double) b.weight, a.value / (double) a.weight));

        double totalValue = 0.0;

        //You loop through the sorted items.
        // If the current item's weight is less than or equal to the remaining capacity
        // you take the whole thing.Action: totalValue += item.value;Update:
        // W -= item.weight; (Reduce the remaining space in your bag).
        for (Item item : items) {
            if (W <= 0) {
                break;
            }
            if (item.weight <= W) {
                totalValue += item.value;
                W -= item.weight;
            } else {
                //Eventually, you will encounter an item that is heavier than the remaining space in your bag ($item.weight > W$).
                // This is where Fractional Knapsack differs from 0/1 Knapsack.
                // Instead of skipping it, you take exactly what fits:
                // Calculation: (double) W / item.weight (This is the percentage of the item that fits).
                // Action: totalValue += item.value * percentage;
                totalValue += item.value * ((double) W / item.weight);
                W = 0;
            }
        }
        return totalValue;
    }
}
