
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        // Step 1: Find maximum factor and minimum price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Frequency of factors
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Calculate gain for each factor
        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {

            for (int j = f; j <= maxFactor; j += f) {
                gain[f] += freq[j];
            }

            gain[f]--; // Exclude itself
        }

        // Step 4: Group bonus purchases by price
        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (gain[factor] > 0 && price < 2 * minPrice) {

                map.put(price,
                    map.getOrDefault(price, 0L) + gain[factor]);
            }
        }

        // Step 5: Greedily buy cheapest bonus purchases
        long remaining = budget;
        long ans = 0;

        for (int price : map.keySet()) {

            long available = map.get(price);

            long take = Math.min(available, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Step 6: Buy normal items using remaining budget
        ans += remaining / minPrice;

        return (int) ans;
    }
}
