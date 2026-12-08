package Algos.Lab4.task3;

public class Item {
    public final int weight;
    public final int value;

    public Item(int weight, int value) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес предмета должен быть положительным");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Ценность предмета не может быть отрицательной");
        }
        this.weight = weight;
        this.value = value;
    }
}
