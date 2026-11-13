package UD2Practica1;

import java.util.Scanner;

/**
 * 
 * Hilo con thread
 */
class hiloConThread extends Thread {
    int cantidadSecuencia;

    hiloConThread(int cantidadSecuencia){
        this.cantidadSecuencia = cantidadSecuencia;
    }

    int a = 0;
    int b = 1;
    public void run() {
        System.out.println("Fibonacci con thread:");
        for (int i = 2; i < cantidadSecuencia; i++) {
            int siguiente = a + b;
            a = b;
            b = siguiente;
            System.err.print(a + " ");
        }
    }
}


/**
 * 
 * MAIN
 */
public class Ejercicio1ConThread{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean noEsEntero = true;
        int numeroEntero = 0;
        // Petición de cantidad números de la secuencia con control de errores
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
        // Creación del hilo
        new hiloConThread(numeroEntero).start();
        scanner.close();
    }
}