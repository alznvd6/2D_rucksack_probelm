import java.util.Arrays;

public class GreedySolver {

    public int solve(Item[] items, int maxW, int maxV) {
        Item[] sortedItems = items.clone();

        Arrays.sort(sortedItems, (a, b) -> Double.compare(b.efficiency, a.efficiency));

        int totalProfit = 0;
        int currentW = 0;
        int currentV = 0;

        for (Item item : sortedItems) {
            if (currentW + item.weight <= maxW && currentV + item.volume <= maxV) {
                currentW += item.weight;
                currentV += item.volume;
                totalProfit += item.profit;
            }
        }
        return totalProfit;
    }
}