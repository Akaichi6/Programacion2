package tema_5.parte_2.simulacos_de_examen.examen2025_2026;

import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--LEYENDA--");
        System.out.println("P = Preparado\nE = Enviado\nR = Recibido\nC = Cancelado\nD = Devolución");
        System.out.print("introduce el estado del pedido: ");
        String estado = sc.nextLine().trim().toUpperCase();
        while (estado.length()>1){
            System.out.println("Has introducido un valor demasidado largo, vuelva a intentar.");
            System.out.print("Introduce el estado del pedido: ");
            estado = sc.nextLine().trim().toUpperCase();
        }
            switch (estado) {
                case "P" -> {
                    System.out.println("Estado del pedido: Preparado");
                }
                case "E" -> {
                    System.out.println("Estado del pedido: Enviado");
                }
                case "R" -> {
                    System.out.println("Estado del pedido: Recibido");
                }
                case "C" -> {
                    System.out.println("Estado del pedido: Cancelado");
                }
                case "D" -> {
                    System.out.println("Estado del pedido: Devolucion");
                }
                default -> {
                    System.out.println("Error, has introducido un valor erroneo, vuelve a intentarlo desde el principio!!! ");
                }
            }
    }
}

