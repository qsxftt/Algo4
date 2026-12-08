package Algos.Lab4.task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnapsackSolver {
    // Состояние ДП: dp[i][w] — максимальная ценность из первых i предметов при вместимости w
    // Базовые случаи: dp[0][w] = 0, dp[i][0] = 0
    // Переход: dp[i][w] = dp[i - 1][w], если не берём предмет i - 1;
    //          при w >= weight[i - 1]: dp[i][w] = max(dp[i - 1][w], dp[i - 1][w - weight] + value)
    // Порядок вычислений: по предметам i = 1..n, внутри по весу w = 0..capacity
    // Временная сложность: O(n * W)
    // Пространственная сложность: O(n * W) (таблица нужна для восстановления выбранных предметов)

    public KnapsackResult solve(List<Item> items, int capacity) {
        if (items == null) {
            throw new IllegalArgumentException("Список предметов не должен быть null");
        }
        if (capacity < 0) {
            throw new IllegalArgumentException("Вместимость рюкзака не может быть отрицательной");
        }

        int n = items.size();
        long[][] dp = new long[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (w >= item.weight) {
                    long candidate = dp[i - 1][w - item.weight] + item.value;
                    if (candidate > dp[i][w]) {
                        dp[i][w] = candidate;
                    }
                }
            }
        }

        List<Integer> selected = new ArrayList<>();
        int remainingWeight = capacity;
        for (int i = n; i >= 1; i--) {
            if (dp[i][remainingWeight] != dp[i - 1][remainingWeight]) {
                selected.add(i - 1);
                remainingWeight -= items.get(i - 1).weight;
            }
        }
        Collections.reverse(selected);

        return new KnapsackResult(dp[n][capacity], selected);
    }
}
