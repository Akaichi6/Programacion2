package tema_5.parte_2.simulacos_de_examen.examen_B;

import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Usuario: ");
        String usuario = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        System.out.print("Contraseña: ");
        String password = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        int long_password = Integer.parseInt(password);
        int intentos = 3;
        do {
            intentos--;
            if(intentos == 0){
                System.out.println("Datos incorrectos. Te queda " + intentos + " intentos.");
            }
        }while(long_password <=4  );
    }
}
