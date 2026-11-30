package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número positivo: ");
        int num = sc.nextInt();

        for (int i = 1; i<=num; i++){
            if(i%2==0){
                System.out.print(i+"\t");
            }
        }
    }
}
