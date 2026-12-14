package tema_6.ejercicios_A;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        double[] A = new double[10];
        for (int i = 0; i < 10; i++) { //se usa arrayA.length porque eso mide exactamente 10
            System.out.print("Introduce el valor del array A: ");
            A[i] = sc.nextDouble();
        }
        System.out.println(Arrays.toString(A));
    }
}
