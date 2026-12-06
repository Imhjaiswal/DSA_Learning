package GreedyAlgorithm;

import java.util.Arrays;

public class FractionalKnapsack {
    // OPTIMAL
    // T.C. - O(NlogN) + O(N) & S.C. - O(1)
    int bruteforce (int weights[][], int capacity) {
        if (weights == null || weights.length == 0 || capacity <= 0) return 0;

        Arrays.sort(weights, (a,b) -> Double.compare((double) b[0]/b[1], (double) a[0]/a[1]));

        double sum = 0;

        for (int i=0; i<weights.length; i++) {
            int value = weights[i][0];
            int weight = weights[i][1];

            if (weight <= capacity) {
                sum += value;
                capacity -= weight;
            } else if (((double) value/weight) * capacity + sum <= capacity) {
                sum += ((double) value/weight) * capacity;
                break;
            }
        }
        
        return (int)sum;
    }
}
