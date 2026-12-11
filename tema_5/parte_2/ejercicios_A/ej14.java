package tema_5.parte_2.ejercicios_A;

import java.util.Scanner;

public class ej14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la canridad de dinero a ingresar (introduce solo numero enteros y solo contará billetes):");
        int dinero = sc.nextInt();
        int billetes500 = 0;
        int billetes200 = 0;
        int billetes100 = 0;
        int billetes50 = 0;
        int billetes20 = 0;
        int billetes10 = 0;
        int billetes5 = 0;

        while (dinero > 0){
            while (dinero>=500){
                dinero -= 500;
                billetes500++;
            }
            while (dinero>=200){
                dinero -= 200;
                billetes200++;
            }
            while (dinero>=100){
                dinero -= 100;
                billetes100++;
            }
            while (dinero>=50){
                dinero -= 50;
                billetes50++;
            }
            while (dinero>=20){
                dinero -= 20;
                billetes20++;
            }
            while (dinero>=10){
                dinero -= 10;
                billetes10++;
            }
            while (dinero>=5){
                dinero -= 5;
                billetes5++;
            }
        }
        if (dinero %  5!= 0) {
            System.out.println("No múltiplo de 5");
            sc.close();
            return;
        }
        if (dinero==0){
            System.out.println("no se admite el 0");
        }
        if (dinero<0){
            System.out.println("el dinero no es negativo");
        }else {
            System.out.println("Billetes de 500: "+billetes500);
            System.out.println("Billetes de 200: "+billetes200);
            System.out.println("Billetes de 100: "+billetes100);
            System.out.println("Billetes de 50: "+billetes50);
            System.out.println("Billetes de 20: "+billetes20);
            System.out.println("Billetes de 10: "+billetes10);
            System.out.println("Billetes de 5: "+billetes5);
        }

    }
}
