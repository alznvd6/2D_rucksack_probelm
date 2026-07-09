public class Item {
    int id;
    int profit;
    int weight;
    int volume;

    double efficiency;

    public Item(int id, int profit, int weight, int volume) {
        this.id = id;
        this.profit = profit;
        this.weight = weight;
        this.volume = volume;
        this.efficiency = (double) profit / (weight + volume);
    }
}