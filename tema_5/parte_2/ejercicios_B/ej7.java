package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cuantas notas vas a introducir?");
        double cantidad_notas = sc.nextDouble();
        double notas = 0;
        double suma = 0;
        for (int i=1; i <= cantidad_notas; i++) {
            System.out.print("Dime número " + i + ": ");
            notas = sc.nextDouble();
            suma += notas;
        }
        double media = suma/cantidad_notas ;
        System.out.println("La media de todas las notas es: "+media);
    }
}
