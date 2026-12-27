import java.util.Arrays;

public class knapsack {
    class item {
        int cost;
        int weight;

        item(int cost, int weight) {
            this.cost = cost;
            this.weight = weight;
        }
    }

    public double fractionalKnapsack(int w, item arr[]) {
        Arrays.sort(arr, (a, b) -> Double.compare(
                (double) b.cost / b.weight,
                (double) a.cost / a.weight));
        double totProfit = 0.0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].weight < w) {
                totProfit += arr[i].cost;
                w -= arr[i].weight;
            } else {
                totProfit += (double) w * arr[i].cost / arr[i].weight;
                break;
            }
        }
        return totProfit;
    }
}
