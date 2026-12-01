package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] palabra = new String[7];
        int sumalongitudes = 0;
        String mayor;
        int posicion = 0 ;

        for (int i = 0;i < palabra.length;i++){
            System.out.println("Introduce la palabra deseada: ");
            palabra[i] = sc.nextLine();
        }
        mayor = palabra[0];
        for (int i= 0; i< palabra.length; i++){
            sumalongitudes = sumalongitudes + palabra[i].length();
            if(mayor.length()<palabra[i].length()){
                mayor = palabra[i];
                posicion = i;

            }

        }
        System.out.println(sumalongitudes);
        System.out.println("la palabra mas larga es " + mayor + ", se encuentra en la posición " + posicion +
                " y la longitud media de las palabras es " + sumalongitudes/palabra.length);



    }
}
