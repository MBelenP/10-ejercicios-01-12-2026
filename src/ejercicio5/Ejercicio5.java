package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        String[] respuestas = new String[8];
        Scanner sc = new Scanner(System.in);
        int si = 0;
        int no = 0;
        int otras = 0;

        for (int i= 0; i < respuestas.length; i++){
            System.out.println("Introduce una respuesta:");
            respuestas[i] = sc.nextLine().trim();

        }
        for (int i= 0; i < respuestas.length; i++) {
            if(respuestas[i].equalsIgnoreCase("si")){
                si++;
            } else if (respuestas[i].equalsIgnoreCase("no")){
                no++;
            }else{
                otras++;
            }
            System.out.println(respuestas[i]);
        }
        System.out.println("respuetas de si: " + si);
        System.out.println("respuetas de no: " + no);
        System.out.println("respuetas de otras: " + otras);

    }
}
