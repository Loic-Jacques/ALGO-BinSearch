package BinarySearch;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("\nKeys to add :");
        int keys = scan.nextInt();
        // System.out.println("Keys [" + keys + "] :");
        
        TableFiller tableFiller = new TableFiller();
        int[] table = tableFiller.fillTable(keys);

        for (int i = 0; i < keys; i++) {
            for (int j = i + 1; j < keys; j++) {
                if (table[i] > table[j]) {
                    int temp = table[i];
                    table[i] = table[j];
                    table[j] = temp;
                }
            }
        }
        
        // for (int i = 0; i < keys; i++) {
        //     System.out.print(table[i] + " ");
        // }
        // System.out.println();

        int toSearch = 0;
        System.out.println("\nValue to search :");
        toSearch = scan.nextInt();
        scan.close();
        int[] value = BinarySearch.binarySearch(table, toSearch);

        if (value[0] == -1)
            System.out.println("\nValue not found.\nTotal number of iterations : " + value[1]);
        else
            System.out.println("\nValue key found at index : " + value[0] + "\nTotal number of iterations : " + value[1]);
    }
}
