package tema_5.parte_2.ejercicios_B;

import java.util.Scanner;

public class ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce N1: ");
        int n1 = sc.nextInt();
        System.out.print("Introduce N2: ");
        int n2 = sc.nextInt();
        int contador = 0;
        while(n1>=n2){
            System.out.print("N2 debe ser mayor que N1, vuelve a introducirlo: ");
            n2 = sc.nextInt();
        }

        for(int i=n1;i<=n2;i++){
                System.out.print(i+" - ");
            if(i%2==0){
                contador++;
            }
        }
        System.out.println("\t\nLa cantidad de pares es: " +contador);
    }
}
