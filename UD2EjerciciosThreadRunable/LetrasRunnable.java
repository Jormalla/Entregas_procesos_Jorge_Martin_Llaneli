package UD2EjerciciosThreadRunable;

class TareaRunnable implements Runnable {

    char letra;
    int numero;

    TareaRunnable(char letra, int numero) {
        this.letra = letra;
        this.numero = numero;
    }

    @Override
    public void run() {
        for (int i = 0; i < numero; i++) {
            System.out.print(letra + " ");
        }
    }

}

public class LetrasRunnable {
    public static void main(String[] args) {
        int numero = 1000;
        // PRIMER HILO
        TareaRunnable tarea1 = new TareaRunnable('t', numero);
        Thread hilo1 = new Thread(tarea1);
        hilo1.start();

        // SEGUNDO HILO
        TareaRunnable tarea2 = new TareaRunnable('x', numero);
        Thread hilo2 = new Thread(tarea2);
        hilo2.start();

        // TERCER HILO
         TareaRunnable tarea3 = new TareaRunnable('a', numero);
        Thread hilo3 = new Thread(tarea3);
        hilo3.start();
    }

    // Al igual que con thread, se ejecutan de forma desordenada y aleatoria. Y al sustituir start() por run() se ejecutan en orden
}
