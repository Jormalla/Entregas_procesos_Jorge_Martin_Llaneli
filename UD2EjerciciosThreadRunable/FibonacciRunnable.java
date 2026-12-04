package UD2EjerciciosThreadRunable;

import java.util.Scanner;

class TareaConRunnable implements Runnable {
    int cantidadSecuencia;
    int a = 0;
    int b = 1;

    // Constructor
    TareaConRunnable(int cantidadSecuencia) {
        this.cantidadSecuencia = cantidadSecuencia;
    }

    @Override
    public void run() {
        System.out.println("Fibonacci con Runnable:");
        for (int i = 1; i <= cantidadSecuencia; i++) {
            int siguiente = a + b;
            a = b;
            b = siguiente;
            System.out.print(a + " ");
        }
    }

}

public class FibonacciRunnable {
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
        
        TareaConRunnable tarea = new TareaConRunnable(numeroEntero);
        Thread hilo = new Thread(tarea);
        hilo.start();
        scanner.close();
    }

}
