package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dia1 = 0, dia2 = 0;
        int hora1 = 0, hora2 = 0;
        String nombreDia1 = "", nombreDia2 = "";
        boolean datosCorrectos = false;

        // Bucle para repetir si los días no son correctos
        while (!datosCorrectos) {
            System.out.print("Introduce primer día: ");
            String inputDia1 = sc.next().toLowerCase();
            switch (inputDia1) {
                case "1": case "lunes": dia1 = 1; nombreDia1 = "lunes"; break;
                case "2": case "martes": dia1 = 2; nombreDia1 = "martes"; break;
                case "3": case "miercoles": case "miércoles": dia1 = 3; nombreDia1 = "miercoles"; break;
                case "4": case "jueves": dia1 = 4; nombreDia1 = "jueves"; break;
                case "5": case "viernes": dia1 = 5; nombreDia1 = "viernes"; break;
                case "6": case "sabado": case "sábado": dia1 = 6; nombreDia1 = "sábado"; break;
                case "7": case "domingo": dia1 = 7; nombreDia1 = "domingo"; break;
                default: dia1 = -1;
            }
            System.out.print("Introduce la hora del " + nombreDia1 + ": ");
            hora1 = sc.nextInt();
            System.out.print("Introduce segundo día: ");
            String inputDia2 = sc.next().toLowerCase();
            switch (inputDia2) {
                case "1": case "lunes": dia2 = 1; nombreDia2 = "lunes"; break;
                case "2": case "martes": dia2 = 2; nombreDia2 = "martes"; break;
                case "3": case "miercoles": case "miércoles": dia2 = 3; nombreDia2 = "miercoles"; break;
                case "4": case "jueves": dia2 = 4; nombreDia2 = "jueves"; break;
                case "5": case "viernes": dia2 = 5; nombreDia2 = "viernes"; break;
                case "6": case "sabado": case "sábado": dia2 = 6; nombreDia2 = "sábado"; break;
                case "7": case "domingo": dia2 = 7; nombreDia2 = "domingo"; break;
                default: dia2 = -1;
            }
            if (dia1 != 7) {
                if (dia2 <= dia1 || dia2 == -1) {
                    System.out.println("El segundo día debe ser posterior al primero.");
                } else {
                    System.out.print("Introduce la hora del " + nombreDia2 + ": ");
                    hora2 = sc.nextInt();
                    datosCorrectos = true; // Salimos del bucle
                }
            } else {
                if (dia2 != 7) {
                    System.out.println("El segundo día debe ser posterior al primero.");
                } else {
                    System.out.print("Introduce la hora del " + nombreDia2 + ": ");
                    hora2 = sc.nextInt();

                    while (hora2 < hora1) {
                        System.out.println("Es domingo y la primera hora es mayor que la segunda");
                        System.out.print("Introduce la hora del " + nombreDia2 + ": ");
                        hora2 = sc.nextInt();
                    }
                    datosCorrectos = true; // Salimos del bucle
                }
            }
        }
        int horasTranscurridas = ((dia2 - dia1) * 24) + (hora2 - hora1);
        System.out.println("Entre las " + hora1 + ":00h del " + nombreDia1 +
                " y las " + hora2 + ":00h del " + nombreDia2 +
                " hay " + horasTranscurridas + " hora/s.");
    }
}

