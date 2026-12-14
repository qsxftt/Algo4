package Algos.Lab4.task1;

public class Main {
    public static void main(String[] args) {
        GridPathsSolver solver = new GridPathsSolver();

        char[][] grid = {
                "....".toCharArray(),
                "....".toCharArray()
        };
        System.out.println("Без стен (2x4): " + solver.solve(grid));

        char[][] gridWithWall = {
                "...".toCharArray(),
                ".#.".toCharArray(),
                "...".toCharArray()
        };
        System.out.println("Со стеной (3x3): " + solver.solve(gridWithWall));
    }
}
