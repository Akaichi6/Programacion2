package tema_5.parte_2.ejercicios_A;

import java.util.Scanner;

public class ej14_solucion {
    private static final int BILLETE_500 = 500;
    private static final int BILLETE_200 = 200;
    private static final int BILLETE_100 = 100;
    private static final int BILLETE_50 = 50;
    private static final int BILLETE_20 = 20;
    private static final int BILLETE_10 = 10;
    private static final int BILLETE_5 = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la cantidad de dinero (solo billetes): ");
        int dinero = sc.nextInt();

        if (dinero < 0) {
            System.out.println("No se admiten negativos");
            sc.close();
            return;
        }
        if (dinero == 0) {
            System.out.println("No se admite importe 0");
            sc.close();
            return;
        }
        if (dinero % BILLETE_5 != 0) {
            System.out.println("No múltiplo de 5");
            sc.close();
            return;
        }

        int[] valores = {
                BILLETE_500, BILLETE_200, BILLETE_100, BILLETE_50,
                BILLETE_20, BILLETE_10, BILLETE_5
        };
        StringBuilder conversion = new StringBuilder();
        for (int valor : valores) {
            int cantidad = dinero / valor;
            dinero %= valor;
            if (cantidad > 0) {
                if (conversion.length() > 0) {
                    conversion.append(' ');
                }
                conversion.append(valor).append(" (x").append(cantidad).append(')');
            }
        }
        System.out.println(conversion);
        sc.close();
    }
}
