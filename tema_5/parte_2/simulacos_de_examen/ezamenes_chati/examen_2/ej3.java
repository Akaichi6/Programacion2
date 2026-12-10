package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.examen_2;

import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una frase donde las palabras esten separadas por comas: ");
        String frase = sc.nextLine();
        String[] palabras = frase.split(",");
        for (int i = 0; i < palabras.length; i++) {
            System.out.println(palabras[i].trim());
        }
        System.out.println("Total de palabras: " + palabras.length);
    }
}
