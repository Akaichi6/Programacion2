package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.examen_1;

import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        do {
            System.out.print("Introduce un numero positivo: ");
            numero = sc.nextInt();
        }while (numero <= 0);
        int suma = 0;
        int contador = 0;
        System.out.print("Los Divisores son: ");
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                System.out.print(i+"\t");
                suma = suma + i;
                contador++;
            }
        }
        if (suma == numero) {
            System.out.println("\nPerfecto");
        } else if (suma>numero) {
            System.out.println("\nAbundante");
        }else  {
            System.out.println("\nDeficiente");
        }
        System.out.println("La suma es: " + suma);
        System.out.println("La cantidad de divisores que tiene es: "+contador);
    }
}
