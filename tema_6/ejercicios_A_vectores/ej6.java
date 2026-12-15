package tema_6.ejercicios_A_vectores;

import java.util.Arrays;
import java.util.Scanner;

public class ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de N: ");
        int n = sc.nextInt();
        System.out.print("Ingrese el valor de M: ");
        int m = sc.nextInt();
        int[] array = new int[n];
        Arrays.fill(array, m);
        System.out.println(Arrays.toString(array));
    }
}
