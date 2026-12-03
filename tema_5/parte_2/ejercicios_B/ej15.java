package tema_5.parte_2.ejercicios_B;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Scanner;

public class ej15 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("00");
        System.out.print("Introduce una hora en formato (HH:MM:SS): ");
        String tiempo = sc.nextLine().trim();
        String hora = tiempo.substring(0,2);
        String minuto = tiempo.substring(3,5);
        String segundo = tiempo.substring(6,8);
        int horaInt = Integer.parseInt(hora);
        int minutoInt = Integer.parseInt(minuto);
        int segundoInt = Integer.parseInt(segundo);
        boolean seg = false;
        boolean min = false;
        boolean hor = false;
        while (horaInt < 0 || horaInt>= 24) {
            System.out.print("Formato incorrecto, vuelve a introducir las horas entre 0 - 23: ");
            horaInt = sc.nextInt();
            hor = true;
        }
        while (minutoInt < 0 || minutoInt >= 60) {
            System.out.print("Formato incorrecto, vuelve a introducir los minutos entre 0 - 60: ");
            minutoInt = sc.nextInt();
            min = true;
        }
        while (segundoInt < 0 || segundoInt >= 60) {
            System.out.print("Formato incorrecto, vuelve a introducir los segundos entre 0 - 60: ");
            segundoInt = sc.nextInt();
            seg = true;
        }
        boolean salida = false;
        while (!salida) {
            Thread.sleep(1000);
                segundoInt++;
                if (segundoInt >= 60) {
                    segundoInt = 0;
                    minutoInt++;
                }
                if (minutoInt >= 60) {
                    minutoInt = 0;
                    horaInt++;
                }
                if (horaInt >= 24) {
                     horaInt = 0;
                }
            System.out.println( df.format(horaInt)+":"+df.format(minutoInt)+":"+df.format(segundoInt));
        }

    }
}
