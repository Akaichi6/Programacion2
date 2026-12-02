package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej12 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce N:");
        int n = sc.nextInt();
        int producto = 0;
        int num_tabla = 0;
        int contador = 0;
        while (n < 0) {
            System.out.println("El nummero introducido debe de ser mayor a 0");
            System.out.print("Introduce de nuevo N:");
            n = sc.nextInt();
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
               producto = i * j;
                System.out.print(producto+"\t");
                if (j == n){
                    System.out.println("\n");
                }
           }
        }
    }
}
