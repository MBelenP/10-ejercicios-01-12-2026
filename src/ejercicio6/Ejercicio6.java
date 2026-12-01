package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] palabra = new String[5];
        String palabraacontar=" ";
        int cuentavocales = 0;
        char vocales;


        for (int i = 0;i < palabra.length;i++) {
            System.out.println("Introduce una palabra: ");
            palabra[i] = sc.nextLine();
        }
        for(int i = 0;i < palabra.length; i++){
            palabraacontar = palabra[i];
            for(int j= 0; j < palabraacontar.length(); j++){
                vocales = palabraacontar.charAt(j);
                if("aeiouAEIOU".indexOf(vocales) != -1){
                    cuentavocales++;
                }
            }System.out.println("La palabra " + palabraacontar + " tiene " + cuentavocales + " vocales y tiene " + palabraacontar.length() + " caracteres.");
            cuentavocales = 0;



        }
    }
}
