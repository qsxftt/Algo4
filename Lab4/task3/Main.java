package Algos.Lab4.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int capacity = scanner.nextInt();

        List<Item> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int weight = scanner.nextInt();
            int value = scanner.nextInt();
            items.add(new Item(weight, value));
        }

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
