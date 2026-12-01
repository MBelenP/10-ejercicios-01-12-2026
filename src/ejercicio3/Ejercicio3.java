package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nombre = new String[8];
        String letra;
        int contador = 0;

        for (int i=0; i< nombre.length; i++){
            System.out.println("Introduce una palabra por pantalla.");
            nombre[i] = sc.nextLine();
        }
        System.out.println("Introduce una letra para buscar la palabra");
        letra = sc.nextLine().toLowerCase();

        for (int i=0; i< nombre.length; i++){
        if(nombre[i].toLowerCase().startsWith(letra)) {
            System.out.println("La palabra encontrada que empieza por la letra " + letra + " es " + nombre[i]);
            contador++;
        }
        }System.out.println("El numero de palabras encontradas que empiezan la letra " + letra + " es " + contador + ".");
    }
}
