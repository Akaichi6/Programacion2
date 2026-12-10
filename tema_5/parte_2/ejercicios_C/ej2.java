package tema_5.parte_2.ejercicios_C;

import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Introduce el segundo número: ");
        int n2 = sc.nextInt();
        while (n1 <0 || n2 <0){
            if (n1<0){
                System.out.println("El primer número no puede ser negativo");
                n1 = sc.nextInt();
            }
            if (n2<0){
                System.out.println("El segundo número no puede ser negativo");
                n2 = sc.nextInt();
            }
        }
        while(n1>n2){
            System.out.println("El segundo no puede ser menor vuelve a intentarlo.");
            System.out.println("Introduce el segundo número: ");
            n2 = sc.nextInt();
        }

        boolean esPrimo = true;
        while (n1<=n2){
            if (n1 <= 1){
                esPrimo = false;
                n1++;
            }else {

                esPrimo = true;

                for (int contador = 0; contador <= Math.sqrt(n1); contador++) {
                    if (n1 % contador == 0) {
                        contador++;
                        esPrimo = false;
                    }
                    if (esPrimo){
                        if (contador <= n2){
                                System.out.println(contador);
                                contador++;
                        }
                    }
                }
                n1++;

            }
        }
    }
}
