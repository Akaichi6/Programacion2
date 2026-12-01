package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número entero positivo mayor que 2: ");
        int n1 = sc.nextInt();

        while (n1 <= 2 ) {
            System.out.print("Has introducido un número menor de 2, vuelve a intentarlo:");
            n1 = sc.nextInt();
        }
        boolean esPrimo = true;
        for (int i = 2; i < n1; i++) {
            if (n1 % i == 0) {
                esPrimo = false;
                break;
            }
        }
        if (esPrimo) {
            System.out.println(n1 + " Es Primo");
        }else  {
            System.out.println(n1 + " No es Primo");
        }
        sc.close();

    }
}
