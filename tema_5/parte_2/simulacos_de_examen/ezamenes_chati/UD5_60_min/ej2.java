package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.UD5_60_min;

import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inttroduce un numero: ");
        int numero = sc.nextInt();
        int suma = 0;
        for (int i = 1; i < numero; i++) {
            if(numero%i==0){
                suma =  suma + i;
            }
        }
        if(suma==numero){
            System.out.println("Perfecto");
        } else if (suma>numero) {
            System.out.println("Abundante");
        } else {
            System.out.println("Deficiente");

        }
    }
}
