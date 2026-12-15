package tema_6.ejercicios_A_vectores;

import java.util.Arrays;
import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] array = new double[10];
        double suma = 0;
        for (int i = 0; i < array.length; i++) {
            System.out.print("Introduce el valor del array: ");
            array[i] = sc.nextDouble();
            suma += array[i];
        }
        System.out.println(Arrays.toString(array));
        System.out.println("Suma: " + suma);
    }
}
