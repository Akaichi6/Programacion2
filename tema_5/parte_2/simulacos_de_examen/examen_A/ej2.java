package tema_5.parte_2.simulacos_de_examen.examen_A;

import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Elija una tarifa (1-3): ");
        int tarifa = sc.nextInt();
        double t_basica = 25, t_familiar=65.5, t_completa= 39.9;
        System.out.print("Número de meses:");
        int meses = sc.nextInt();
        int intentos_1 = 2;
        while (intentos_1>=0){
            intentos_1--;
            if(intentos_1==0){
                break;
            }
            System.out.println("Te quedan "+intentos_1+" intentos.");
            while (tarifa < 0 || tarifa > 3) {
                System.out.print("Elija una tarifa (1-3): ");
                tarifa = sc.nextInt();
                if (tarifa < 0 || tarifa > 3) {
                    System.out.println("Te quedan "+intentos_1+" intentos.");
                }
            }
        }
        int intentos_2 = 3;
        while (meses<0 || meses>12){
            intentos_2--;
            System.out.print("Número de meses:");
            meses = sc.nextInt();
            System.out.println("Te quedan "+intentos_2+" intentos.");
        }
        int intentos = 3;
        double total;
        boolean salir = false;
        while (intentos > 0) {
            intentos--;
            switch (tarifa) {
                case 1:
                    total = meses * t_basica;
                    System.out.println("El total de meses es: " + total+"€");
                    salir = true;
                    break;
                case 2:
                    total = meses * t_completa;
                    System.out.println("El total de meses es: " + total+"€");
                    salir = true;
                    break;
                case 3:
                    total = meses * t_familiar;
                    System.out.println("El total de meses es: " + total+"€");
                    salir = true;
                    break;
                default:
                    System.out.println("has introducido una tarifa incorrecta, recuerda que es del 1 al 3");
                    System.out.println("Elija una tarifa correcta");
                    break;
            }
            if (salir) {
                break;
            }
        }

    }
}
