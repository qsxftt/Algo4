package Algos.Lab4.task3;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        int capacity = 6;
        List<Item> items = List.of(
                new Item(2, 6),
                new Item(3, 8),
                new Item(4, 9),
                new Item(1, 3)
        );

        KnapsackSolver solver = new KnapsackSolver();
        KnapsackResult result = solver.solve(items, capacity);

        System.out.println(result.maxValue);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < result.selectedItems.size(); i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(result.selectedItems.get(i));
        }
        System.out.println(output);
    }
}
