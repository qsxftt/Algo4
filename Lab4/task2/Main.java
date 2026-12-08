package Algos.Lab4.task2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String first = scanner.next();
        String second = scanner.next();

        LcsSolver solver = new LcsSolver();
        LcsResult result = solver.solve(first, second);

        System.out.println(result.length);
        System.out.println(result.sequence);
    }
}
