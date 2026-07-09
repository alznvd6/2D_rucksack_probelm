public class BacktrackingSolver {
    private int maxProfit = 0;

    public int solve(Item[] items, int maxW, int maxV) {
        maxProfit = 0;
        backtrack(items, 0, maxW, maxV, 0);
        return maxProfit;
    }

    private void backtrack(Item[] items, int index, int remW, int remV, int currentProfit) {
        if (currentProfit > maxProfit) {
            maxProfit = currentProfit;
        }

        if (index == items.length) return;


        Item item = items[index];
        if (remW >= item.weight && remV >= item.volume) {
            backtrack(items, index + 1, remW - item.weight, remV - item.volume, currentProfit + item.profit);
        }

        backtrack(items, index + 1, remW, remV, currentProfit);
    }
}