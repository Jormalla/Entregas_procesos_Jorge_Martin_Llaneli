package UD2Practica1;

import java.util.Scanner;

class hiloConThread extends Thread{
    char letra;
    int numero;

}

public class LetrasThread {
    public static void main(String[] args) {
        boolean noEsEntero;
        int numeroEntero = 0;
        Scanner scanner = new Scanner(System.in);
       do {
            try {
                noEsEntero = false;
                System.out.print("Introduce cuantos números quieres ver de la secuencia: ");
                numeroEntero = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {
                noEsEntero = true;
                System.out.println("¡ERROR! Debes introducir un número entero");
            }
        } while (noEsEntero);  
    }
}
