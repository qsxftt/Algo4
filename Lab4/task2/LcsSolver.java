package Algos.Lab4.task2;

public class LcsSolver {
    // Состояние ДП: dp[i][j] — длина LCS для первых i символов строки a и первых j символов строки b
    // Базовые случаи: dp[0][j] = 0, dp[i][0] = 0
    // Переход: если a[i - 1] == b[j - 1], то dp[i][j] = dp[i - 1][j - 1] + 1;
    //          иначе dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])
    // Порядок вычислений: по строкам i = 1..n, внутри по столбцам j = 1..m
    // Временная сложность: O(n * m)
    // Пространственная сложность: O(n * m)

    public LcsResult solve(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Строки не должны быть null");
        }

        int n = a.length();
        int m = b.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder sequence = new StringBuilder();
        int i = n;
        int j = m;
        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                sequence.append(a.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return new LcsResult(dp[n][m], sequence.reverse().toString());
    }
}
