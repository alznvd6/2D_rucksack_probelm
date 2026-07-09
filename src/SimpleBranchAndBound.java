import java.util.Arrays;

public class SimpleBranchAndBound {
    private int maxProfit = 0;

    public int solve(Item[] items, int maxW, int maxV) {
        maxProfit = 0;
        Arrays.sort(items, (a, b) -> Double.compare(b.efficiency, a.efficiency));

        backtrackWithBound(items, 0, maxW, maxV, 0);

        return maxProfit;
    }

    private void backtrackWithBound(Item[] items, int index, int remW, int remV, int currentProfit) {
        if (currentProfit > maxProfit) {
            maxProfit = currentProfit;
        }

        if (index == items.length) return;

        if (calculateSimpleBound(items, index, remW, remV, currentProfit) <= maxProfit) {
            return;
        }

        Item item = items[index];
        if (remW >= item.weight && remV >= item.volume) {
            backtrackWithBound(items, index + 1, remW - item.weight, remV - item.volume, currentProfit + item.profit);
        }

        backtrackWithBound(items, index + 1, remW, remV, currentProfit);
    }

    private double calculateSimpleBound(Item[] items, int index, int remW, int remV, int currentProfit) {
        double bound = currentProfit;
        int w = remW;
        int v = remV;
        int j = index;

        while (j < items.length && items[j].weight <= w && items[j].volume <= v) {
            w -= items[j].weight;
            v -= items[j].volume;
            bound += items[j].profit;
            j++;
        }

        if (j < items.length) {
            double fractionW = (double) w / items[j].weight;
            double fractionV = (double) v / items[j].volume;
            bound += items[j].profit * Math.min(fractionW, fractionV);
        }

        return bound;
    }
}