package tema_5.parte_2.ejercicios_C;

import java.util.List;
import java.util.Scanner;

public class ej1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce dos numeros para comprobar si el primero es mayor que el segundo y ordenaremos números dentro de ese rango de forma ascendente y descendente.");
        System.out.print("Introduce el primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Introduce el segundo número: ");
        int n2 = sc.nextInt();
        int descendente = n1;
        int ascendente = n2;
        while (n1 > n2) {
            System.out.println("Has introduido un numero menor en el segundo, vuelve a intentarlo: ");
            n2 = sc.nextInt();
        }
        System.out.print("Orden Ascendente:\t" );
        while (descendente <= n2) {
            System.out.print(descendente+"\t");
            descendente++;
        }
        System.out.println(" ");
        System.out.print("Orden Descendente: " );
        int reverse = n1;
        while (n1<=n2) {
            System.out.print(n2+"\t");
            n2--;
        }

    }
}
