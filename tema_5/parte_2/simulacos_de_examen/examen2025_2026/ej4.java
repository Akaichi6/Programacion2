package tema_5.parte_2.simulacos_de_examen.examen2025_2026;

import java.util.Scanner;

public class ej4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número positivo:(0 para salir): ");
        String n = sc.nextLine().trim();
        System.out.print("Posición a partir de la cual vas a partir el número: ");
        int posicion = sc.nextInt();
        int n_int = Integer.parseInt(n);
        int longitud = n.length();
        while (n_int <= 0 || posicion > longitud) {
            if (n_int <0) {
                System.out.println("Has introducido un número negativo, vuelve a intentarlo: ");
            } else if (n_int == 0) {
                break;
            } else {
                System.out.println("Has introducido un número es mas corto que la posición que has introducido, intentalo de nuevo");
            }
            System.out.print("Número positivo:(0 para salir): ");
            n_int = sc.nextInt();
        }
        while (n_int !=0){
            String parte1 = n.substring(0, posicion-1);
            String parte2 = n.substring( posicion-1);
            System.out.println("Parte 1: "+parte1+"\nParte 2: "+parte2);
            System.out.print("Número positivo:(0 para salir): ");
            n_int = sc.nextInt();
        }
    }
}
