package tema_5.parte_2.simulacos_de_examen.examen_A;

import java.util.Scanner;

public class ej4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        String n1 = sc.nextLine().trim();
        int n1_int = Integer.parseInt(n1);
        int longitud = n1.length();
        System.out.print("Introduce la posición dentro del número: ");
        String posicion = sc.nextLine().trim();
        int posicion_int = Integer.parseInt(posicion);
        System.out.print("Introduce el nuevo dígito: ");
        String nuevo_numero = sc.nextLine().trim();

        String parte1 = n1.substring(0, posicion_int-1);
        String parte2 = n1.substring(posicion_int, longitud);
        String completo = parte1 + nuevo_numero + parte2;
        double saldo = Double.parseDouble(completo);
        System.out.println("El número resultante es "+completo);

        int suma = 0;
        for (int i = 0; i<=longitud-1; i++) {
            char letra = completo.charAt(i);
            int letra_int = Integer.parseInt(letra+"");
            suma += letra_int;
        }
        double media = (double) suma / longitud;
        System.out.println("La media de sus dígitos es "+ media);
    }
}
