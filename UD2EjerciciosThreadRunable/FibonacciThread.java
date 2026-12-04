package UD2EjerciciosThreadRunable;

import java.util.Scanner;

/**
 * 
 * Hilo con thread
 */
class HiloConThread extends Thread {
    int cantidadSecuencia;

    HiloConThread(int cantidadSecuencia){
        this.cantidadSecuencia = cantidadSecuencia;
    }

    int a = 0;
    int b = 1;
    public void run() {
        System.out.println("Fibonacci con thread:");
        for (int i = 1; i <= cantidadSecuencia; i++) {
            int siguiente = a + b;
            a = b;
            b = siguiente;
            System.out.print(a + " ");
        }
    }
}


/**
 * 
 * MAIN
 */
public class FibonacciThread{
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
        new HiloConThread(numeroEntero).start();
        scanner.close();
    }
}