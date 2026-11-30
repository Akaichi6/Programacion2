package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un N: ");
        int num = sc.nextInt();
        int multiplos3 = 0;
        for (int i = 1; i < num; i++) {
            if(i%3==0){
                multiplos3++;
            }
        }
        System.out.println("Cantidad de multiplos de 3: "+multiplos3);

    }
}
