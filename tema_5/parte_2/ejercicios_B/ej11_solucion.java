package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej11_solucion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroAnterior = 0;
        int numerosValidos = 0;
        int numerosInvalidos = 0;

        while (true) {
            System.out.print("Número " + (numerosValidos + 1) + ": ");
            int numero = sc.nextInt();
            if (numero == 0) {
                break;
            }

            if (numero > numeroAnterior) {
                numerosValidos++;
                numeroAnterior = numero;
            } else {
                numerosInvalidos++;
                System.out.println("Fallo! Errores " + numerosInvalidos);
            }
        }

        System.out.println("-----------------------------");
        System.out.println("Total de números introducidos: " + (numerosValidos + numerosInvalidos));
        System.out.println("Total de números válidos: " + numerosValidos);
        System.out.println("Total de fallos: " + numerosInvalidos);
        sc.close();
    }
}
