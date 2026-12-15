package tema_6.ejercicios_A_vectores;

import java.util.Scanner;

public class ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double aleatorio = Math.random();
        System.out.print("Ingrese el número a comparar: ");
        double n1 = sc.nextDouble();
        double[] array = new double[100];

        for (int i = 1; i < array.length; i++) {
            System.out.println(i);
            array[i] = aleatorio;
            if (i == n1) {
                System.out.print(i+"\t");
            } else if (i > n1) {
                System.out.print(i+"\t");
            }
        }
    }
}
