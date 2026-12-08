package Algos.Lab4.task1;

public class GridPathsSolver {
    // Состояние ДП: dp[r][c] — количество путей из (0, 0) в клетку (r, c)
    // Базовый случай: dp[0][0] = 1 (если стартовая клетка свободна)
    // Переход: если grid[r][c] == '#', то dp[r][c] = 0; иначе dp[r][c] = dp[r - 1][c] + dp[r][c - 1]
    // Порядок вычислений: по строкам сверху вниз, внутри строки слева направо
    // Временная сложность: O(rows * cols)
    // Пространственная сложность: O(rows * cols)

    public long solve(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) {
            throw new IllegalArgumentException("Сетка не должна быть пустой");
        }

        int rows = grid.length;
        int cols = grid[0].length;
        for (int r = 0; r < rows; r++) {
            if (grid[r] == null || grid[r].length != cols) {
                throw new IllegalArgumentException("Все строки сетки должны иметь длину " + cols);
            }
        }

        if (grid[0][0] == '#' || grid[rows - 1][cols - 1] == '#') {
            return 0;
        }

        long[][] dp = new long[rows][cols];
        dp[0][0] = 1;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 && c == 0) {
                    continue;
                }
                if (grid[r][c] == '#') {
                    dp[r][c] = 0;
                    continue;
                }
                long ways = 0;
                if (r > 0) {
                    ways += dp[r - 1][c];
                }
                if (c > 0) {
                    ways += dp[r][c - 1];
                }
                dp[r][c] = ways;
            }
        }

        return dp[rows - 1][cols - 1];
    }
}
