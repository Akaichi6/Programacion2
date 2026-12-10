package tema_5.parte_2.simulacos_de_examen.examen_A;

import java.util.ArrayList;
import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número (0 para salir): ");
        int n = sc.nextInt();
        int contador = 0;
        ArrayList<Integer> lista = new ArrayList<>();
        while (n != 0) {
            for (int i = 1; i <= n; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    contador++;
                    System.out.print("<("+i+")>\t");
                    lista.add(i);
                } else if (i % 3 == 0) {
                    System.out.print("("+i+")\t");
                    lista.add(i);
                    contador++;
                }else if (i % 5 == 0) {
                    System.out.print("<"+i+">\t");
                    lista.add(i);
                    contador++;
                }else {
                    System.out.print(i+"\t");
                }
            }
            System.out.print("\nIntroduce un número (0 para salir): ");
            n = sc.nextInt();
        }
        System.out.println("La cantidad de números marcados son: " + contador);
        System.out.println("Los Números marcados son: " + lista);
    }
}
