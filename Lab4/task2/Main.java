package Algos.Lab4.task2;

public class Main {
    public static void main(String[] args) {
        String first = "ABCBDAB";
        String second = "BDCAB";

        LcsSolver solver = new LcsSolver();
        LcsResult result = solver.solve(first, second);

        System.out.println(result.length);
        System.out.println(result.sequence);
    }
}
