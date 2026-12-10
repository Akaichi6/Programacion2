package tema_5.parte_2.simulacos_de_examen.ezamenes_chati.UD5_60_min;

import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero positivo: ");
        int num = sc.nextInt();
        while(num<=0){
            System.out.print("Introduce un numero positivo: ");
            num = sc.nextInt();
        }
        int contador = 0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                System.out.print(i+"\t");
                contador++;
            }
        }
        System.out.println("\nLa cantidad de divisores que tiene es: "+contador);

    }
}
