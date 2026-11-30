package tema_5.parte_2.ejercicios_B;

import java.time.LocalDate;
import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿En que año naciste?: ");
        int anio = sc.nextInt();
        int anio_actual = LocalDate.now().getYear();
        int edad = anio_actual - anio;

        for (int i = 1; i<=edad; i++){
            System.out.println("Has cumplido "+ i + " años");
        }
    }
}
