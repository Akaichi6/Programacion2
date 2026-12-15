package tema_6.ejercicios_A_vectores;

import java.util.Arrays;
import java.util.Scanner;

public class ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de P: ");
        int p = sc.nextInt();
        System.out.print("Ingrese el valor de Q: ");
        int q = sc.nextInt();
        int [] array = new int [q+1];
        int posicion = 0;
        for (int i = 0; i < array.length; i++) {
            array [i] = p;
            p++;
            System.out.print(p-1+"\t");
        }
        System.out.println(" ");
        System.out.println(Arrays.toString(array));
    }
}
