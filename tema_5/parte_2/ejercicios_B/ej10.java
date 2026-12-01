package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();
        System.out.print("Introduce una letra: ");
        String letra = sc.nextLine();
        int contadorLetra = 0;

        for (int i = 0; i<frase.length(); i++){
            char letra_encontrada = frase.charAt(i);
            if (letra_encontrada==letra.charAt(0)){
                contadorLetra++;
            }
        }
        System.out.println("La letra '" + letra + "' aparece " + contadorLetra + " veces en la frase: " + frase);
    }
}
