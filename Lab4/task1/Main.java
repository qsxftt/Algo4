package Algos.Lab4.task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();

        char[][] grid = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            String row = scanner.next();
            if (row.length() != cols) {
                throw new IllegalArgumentException("Ожидалась строка длины " + cols);
            }
            grid[r] = row.toCharArray();
        }

        GridPathsSolver solver = new GridPathsSolver();
        System.out.println(solver.solve(grid));
    }
}
