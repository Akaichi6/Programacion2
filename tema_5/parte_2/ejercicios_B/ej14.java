package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la altura de las pirámide: ");
        int altura = sc.nextInt();
        System.out.print("introduce el carácter de relleno: ");
        char simbolo = sc.next().charAt(0);
        while (altura<0){
            System.out.print("Introduce la altura de las pirámide de nuevo: ");
            altura = sc.nextInt();
        }
        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= altura - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                if (i == 1 || i == altura || k == 1 || k == (2 * i - 1)) {
                    System.out.print(simbolo);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
