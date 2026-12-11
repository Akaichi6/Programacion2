package tema_5.parte_2.repaso.Operador_modulo_y_divisibilidad;

import java.util.Scanner;

public class practica1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero entero positivo: ");
        int num = sc.nextInt();
        while (num<=0){
            System.out.print("Introduce un numero entero positivo: ");
            num = sc.nextInt();
        }
        for (int i = 1;i<=num;i++){
            if (i%2==0){
                System.out.print(i+"\t");
            }
        }
    }
}
