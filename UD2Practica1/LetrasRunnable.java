package UD2Practica1;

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
        TareaRunnable tarea = new TareaRunnable('t', numero);
        Thread hilo = new Thread(tarea);
        hilo.start();
    }
}
