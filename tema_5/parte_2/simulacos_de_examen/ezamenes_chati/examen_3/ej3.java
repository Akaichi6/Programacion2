package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.examen_3;

import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase: ");
        String frase = sc.nextLine();
        String[] palabra = frase.split("\\s+");
        for (int i = 1; i <= palabra.length; i++) {
            if (palabra[i].length() >5) {}

        }

    }
}
