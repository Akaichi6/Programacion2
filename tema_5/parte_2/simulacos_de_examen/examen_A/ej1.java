package tema_5.parte_2.simulacos_de_examen.examen_A;

import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la letra del día: ");
        String dia = sc.nextLine().trim().toUpperCase();

        switch (dia) {
            case "L":
                System.out.println("Lunes - día laborable");
                break;
            case "M":
                System.out.println("Martes - día laborable");
                break;
            case "X":
                System.out.println("Miercoles - día Laborable");
                break;
            case "J":
                System.out.println("Jueves - día laborable");
                break;
            case "V":
                System.out.println("Viernes - día laborable");
                break;
            case "S":
                System.out.println("Sábado - Fin de semana");
                break;
            case "D":
                System.out.println("Domingo - Fin de semana");
                break;
            default:
                System.out.println("Has introducido una letra no válida");
                break;
        }
    }
}
