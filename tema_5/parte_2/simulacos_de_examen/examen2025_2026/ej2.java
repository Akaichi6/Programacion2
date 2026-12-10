package tema_5.parte_2.simulacos_de_examen.examen2025_2026;

import java.util.Scanner;

public class ej2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("------\n"+"|MENÚ|\n"+"------");
        System.out.println("\t\tTipos de cliente\n\t\t\t----------------\n\t\t\t1.Cliente Estandar.\n\t\t\t2.Cliente Premium.\n\t\t\t3.Cliente Empresa.");
        int intentos = 3;
        int opcion;
        while (intentos >0) {
            intentos--;
            System.out.print("Elija un tipo de cliente (numérico del 1 al 3): ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Tipo: Cliente Estandar");
                    System.out.println("Descuento anual: 30 €");
                    break;
                case 2:
                    System.out.println("Tipo: Cliente Premium");
                    System.out.println("Descuento anual: 75.95 €");
                    break;
                case 3:
                    System.out.println("Tipo: Cliente Empresa");
                    System.out.println("Descuento anual: 210.5 €");
                    break;
            }
            if (opcion == 1||opcion==2||opcion==3) {
                break;
            }
        }

    }

}
