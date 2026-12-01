package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] email = new String[6];
        String dominioabuscar;
        int vecesencontrado = 0;

        for (int i = 0; i < email.length; i++) {
            System.out.println("Introduce un email: ");
            email[i] = sc.nextLine();
        }
        System.out.println("introduce un dominio a buscar:");
        dominioabuscar= sc.nextLine().toLowerCase();

        for(int i =0; i<email.length; i++){
            if(email[i].toLowerCase().endsWith(dominioabuscar)){
                System.out.println("el dominio buscado " + dominioabuscar + " coincide con " + email[i] + ".");
                vecesencontrado++;
            }
        }
        System.out.println("El dominio " + dominioabuscar + " se ha encontrado " + vecesencontrado + " vez/veces.");
    }
}
