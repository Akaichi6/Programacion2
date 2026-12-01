package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int intento=1;
        int numero_anterior = 0;
        int numerosValidos = 0;
        int numerosInvalidos = 0;
        int numMax = 0;
        do {
            System.out.print("Número "+ intento +": ");
            numero = sc.nextInt();
            if (numero > numero_anterior) {
                numerosValidos++;
            }else if (numero ==0) {
                intento--;
            }else {
                numerosInvalidos++;
                System.out.println("Fallo! Errores "+numerosInvalidos);
                intento--;
            }
             numero_anterior = numero;
            intento++;
        } while (numero != 0);
        System.out.println("-----------------------------");
        System.out.println("Total de números introducidos: " + (intento+1));
        System.out.println("Total de números válidos: "+numerosValidos);
        System.out.println("Total de fallos: "+ numerosInvalidos);
    }
}
