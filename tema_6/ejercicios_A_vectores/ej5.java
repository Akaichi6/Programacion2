package tema_6.ejercicios_A_vectores;

import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] array = new double[20];
        double suma_positivos = 0;
        double suma_negativos = 0;
        double media_positivos=0;
        double media_negativos=0;
        for (int i = 0; i < array.length; i++) {
            System.out.print("Introduce el valor del array: ");
            array[i] = sc.nextDouble();
            if (array[i] > 0) {
                suma_positivos += array[i];
            } else {
                suma_negativos += array[i];
            }
        }
        media_positivos = suma_positivos/array.length;
        media_negativos = suma_negativos/array.length;
        System.out.println("suma positivos: " + suma_positivos);
        System.out.println("suma negativos: " + suma_negativos);
        System.out.println("El media de positivos es: " + media_positivos);
        System.out.println("El media de negativos es: " + media_negativos);
    }
}
