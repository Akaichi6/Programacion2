package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int num = sc.nextInt();
        if (num>=0){
            for (int i = 1; i<=num; i++){
                System.out.print("*");
            }
        }
        if (num<0){
            int num_p = Math.abs(num);
            for (int i = 1; i<=num_p; i++){
                System.out.print("#");
            }
        }
    }
}
