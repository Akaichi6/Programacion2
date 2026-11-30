package tema_5.parte_2.ejercicios_B;

public class ej5 {
    public static void main(String[] args) {
        int elevado = 0;
        int suma = 0;
        for (int i = 1; i<=5; i++){
            elevado = (int) Math.pow(i,2);
            suma = suma + elevado;
        }
        System.out.println("La suma de los cuadrados es: "+suma);
    }
}
