package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tntroduce una palabra:");
        String palabra = sc.nextLine().trim().toLowerCase();

        int longitud = palabra.length();
        longitud = longitud/2;

        for (int i = 0; i<longitud; i++){
            System.out.println(palabra);
        }
    }
}
