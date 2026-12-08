package Algos.Lab4.task3;

import java.util.List;

public class KnapsackResult {
    public final long maxValue;
    public final List<Integer> selectedItems;

    public KnapsackResult(long maxValue, List<Integer> selectedItems) {
        this.maxValue = maxValue;
        this.selectedItems = selectedItems;
    }
}
