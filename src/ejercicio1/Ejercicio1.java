package ejercicio1;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nombre = new String[5];



        for(int i=0; i< nombre.length; i++){
        System.out.println("Introduce un nombre por pantalla");
        nombre[i]= sc.nextLine();
        }
        for(int i=0;i<nombre.length; i++) {
            System.out.print(nombre[i].toUpperCase() + "(" + nombre[i].length()+ ")" + ", ");
        }

    }
}
