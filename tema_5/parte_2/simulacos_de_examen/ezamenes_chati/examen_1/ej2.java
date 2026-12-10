package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.examen_1;

import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el numero limite: ");
        int numero = sc.nextInt();
        for (int i = 1; i <= numero; i++) {
           if (i % 6 == 0 && i % 4 == 0) {
               System.out.print(i+"\t");
           }
        }
    }
}
