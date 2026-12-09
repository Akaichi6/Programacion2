package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la altura del árbol: ");
        int altura = sc.nextInt();

        while (altura < 4) {
            System.out.print("La altura debe ser al menos 4: ");
            altura = sc.nextInt();
        }

        System.out.println(" *");

        for (int i = 1; i <= altura - 3; i++) {
            if (i == 1) {
                System.out.println(" ^");
            } else {
                System.out.println(" ^ ^");
            }
        }

        int anchoBase = altura + 5;
        for (int i = 0; i < anchoBase; i++) {
            System.out.print("^");
        }

        System.out.println();
        System.out.println(" Y");

        sc.close();
    }
}
