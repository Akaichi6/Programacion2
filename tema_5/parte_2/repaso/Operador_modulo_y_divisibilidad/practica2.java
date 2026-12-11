package tema_5.parte_2.repaso.Operador_modulo_y_divisibilidad;

import java.util.Scanner;

public class practica2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce N: ");
        int n = sc.nextInt();
        while (n<=0){
            System.out.print("Introduce un numero entero positivo: ");
            n = sc.nextInt();
        }
        int contador = 0;
        for (int i = 1; i <= n; i++){
            if(i%3==0){
                contador++;
            }
        }
        System.out.println("cantidad de multiplos de 3: "+contador);
    }
}
