package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] palabras = new String[8];
        String palabraacomparar;
        int vecesencontrado = 0;
        boolean encontrado = false;
        int numerodiferencia=0;

        for (int i = 0; i < palabras.length; i++) {
            System.out.println("Introduce una palabra: ");
            palabras[i] = sc.nextLine();
        }
        for (int i = 0; i< palabras.length; i++){
            palabraacomparar = palabras[i];
            for(int j = 0; j< palabras.length; j++){
                if(palabraacomparar.equalsIgnoreCase(palabras[j])){
                    vecesencontrado++;
                    encontrado =true;
                    palabras[j] = palabraacomparar + numerodiferencia;
                    numerodiferencia++;

                }
            } if (encontrado && vecesencontrado>=2){
                System.out.println("la palabra " + palabraacomparar + " ha aparecedido " + vecesencontrado + " veces.");
            }
                encontrado = false;
                vecesencontrado = 0;

        }
    }
}
