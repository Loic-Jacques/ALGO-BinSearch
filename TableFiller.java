package BinarySearch;

import java.util.Random;

public class TableFiller {

    public int[] fillTable(int keys) {
        int[] table = new int[keys];
        Random random = new Random();
        for (int i = 0; i < keys; i++) {
            table[i] = random.nextInt(keys * 100);
        }

        return table;
    }
}
