package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombre = new String[6];
        String nombreabuscar;
        boolean nencontrado = false;
        int vecesencontrado = 0;

        for (int i = 0; i < nombre.length; i++){
            System.out.println("Introduce un nombre");
            nombre[i] = sc.nextLine();
        }
        System.out.println("Introduce un nombre a buscar");
        nombreabuscar = sc.nextLine();

        for (int i = 0; i < nombre.length; i++) {
            if (nombre[i].equalsIgnoreCase(nombreabuscar)){
                System.out.println("Encontrado en la posición " + i);
                nencontrado = true;
                vecesencontrado++;
            }
        }
        if (!nencontrado) {
            System.out.println("No se ha encontrado");
        } else{
            System.out.println("El nombre " + nombreabuscar + " ha sido encontrado " + vecesencontrado + " veces.");

        }



    }
}
