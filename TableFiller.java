package BinarySearch;

import java.util.Random;

public class TableFiller {

    public int[] fillTable(int keys) {
        int[] table = new int[keys];

        for (int i = 0; i < keys; i++) {
            table[i] = Math.abs(new Random().nextInt()/100000);
        }

        return table;
    }
}
