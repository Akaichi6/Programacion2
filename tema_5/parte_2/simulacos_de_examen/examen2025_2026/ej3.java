package tema_5.parte_2.simulacos_de_examen.examen2025_2026;

import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número (0 para salir): ");
        int n = sc.nextInt();
        while (n !=0) {
            for (int i = 1; i <= n; i++) {

                if (i % 4 == 0 && i % 6 == 0) {
                    System.out.print("{["+i+"]}\t");
                }else if (i % 4 == 0) {
                    System.out.print("["+i+"]\t");
                }else if (i % 6 == 0) {
                    System.out.print("{"+i+"}\t");
                }else {
                    System.out.print(i+"\t");
                }
            }
            System.out.print("\nIntroduce un número (0 para salir): ");
            n = sc.nextInt();
        }

    }
}
