package tema_5.parte_2.repaso.split;

import java.util.Scanner;

public class practica1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una hora en formato (HH:MM:SS): ");
        String tiempo = sc.nextLine();
        String [] partes = tiempo.split(":");
        partes[0] = partes[0].trim();
        partes[1] = partes[1].trim();
        partes[2] = partes[2].trim();
        int hora = Integer.parseInt(partes[0]);
        int minuto = Integer.parseInt(partes[1]);
        int segundo = Integer.parseInt(partes[2]);

        while (hora>=24){
            System.out.println("introduce una hora entre 00 y 23: ");
        hora = sc.nextInt();
        }
    }
}
