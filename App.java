package EjercicioBubbleSort;

import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Ingrese el número de calificaciones: ");
        int numeroCalificaciones = scanner.nextInt();
        
    
        int[] calificaciones = new int[numeroCalificaciones];
        
        System.out.println("Ingrese las calificaciones:");
        for (int i = 0; i < numeroCalificaciones; i++) {
            System.out.print("Calificación " + (i + 1) + ": ");
            calificaciones[i] = scanner.nextInt();
        }
        
       
       
        BubbleSort bubbleSort = new BubbleSort();
        bubbleSort.sort(calificaciones);
        
       
        System.out.println("Calificaciones: " + Arrays.toString(calificaciones));
        
        scanner.close();
    }
}

