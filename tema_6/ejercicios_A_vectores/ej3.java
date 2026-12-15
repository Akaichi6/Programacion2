package tema_6.ejercicios_A_vectores;

import java.util.Arrays;
import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[]  array = new double[10];
        double max = 0;
        for (int i = 0; i < array.length; i++) {
            System.out.print("Introduce el valor del array: ");
            array[i] = sc.nextDouble();
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println(Arrays.toString(array));
        System.out.println("Max: " + max);
    }
}
