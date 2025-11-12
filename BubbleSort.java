package EjercicioBubbleSort;


import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

    public static void sort(int[] arr) {
        int n = arr.length;
        boolean swapped = false;

        for (int i = 0; i < n; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Se realiza el intercambio
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}


