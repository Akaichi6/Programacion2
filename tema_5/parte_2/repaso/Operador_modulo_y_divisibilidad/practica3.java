package tema_5.parte_2.repaso.Operador_modulo_y_divisibilidad;

import java.util.Scanner;

public class practica3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer numero: ");
        int a = sc.nextInt();
        System.out.print("Introduce el segundo numero: ");
        int b = sc.nextInt();
        while(a>b){
            System.out.print("Has introducido el primer numero mayor que el segundo numero, intentalo de nuevo.");
            System.out.print("Introduce el primer numero de nuevo");
            a = sc.nextInt();
        }
        int contador = 0;
        for(int i=a;i<=b;i++){
            System.out.print(i+"\t-\t");
            if(i%2==0){
                contador++;
            }
        }
        System.out.println("\nLa cantidad de pares es: "+contador);
    }
}
