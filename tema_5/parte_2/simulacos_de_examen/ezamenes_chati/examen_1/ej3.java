package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.examen_1;

import java.util.Arrays;
import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine().trim();
        String[] palabras = frase.trim().split("\\s+");
        int contadorPalabras = 0;
        int contadorLargas = 0;
        for (int i = 0; i < palabras.length; i++) {
            contadorPalabras++;
            if (palabras[i].length() >5) {
                contadorLargas++;
            }
        }
        System.out.println("Palabras: " + contadorPalabras);
        System.out.println("Largas: " + contadorLargas);
    }
}
