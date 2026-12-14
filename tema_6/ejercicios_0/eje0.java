package tema_6.ejercicios_0;

public class eje0 {
    public static void main(String[] args) {
        int[] arrayA = {10,20,30,40,50};
        int[] arrayB = {60,70,80,90,100};
        int r = arrayA[3] + arrayB[4];
        System.out.println(r);
        int[] arrayC = new int[5];
        arrayC[1] = r + arrayA[0];
        System.out.println(arrayC[1]);
    }
}
