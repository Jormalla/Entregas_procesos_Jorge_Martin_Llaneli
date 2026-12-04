package UD2EjerciciosThreadRunable;

class HiloConThread extends Thread {
    char letra;
    int numero;

    HiloConThread(char letra, int numero) {
        this.letra = letra;
        this.numero = numero;
    }

    public void run() {
        for (int i = 0; i < numero; i++) {
            System.out.print(letra + " ");
        }
    }

}

public class LetrasThread {
    public static void main(String[] args) {
        int numero = 1000;
        // PRIMER HILO
        new HiloConThread('t', numero).start();
        // SEGUNDO HILO
        new HiloConThread('x', numero).start();
        // TERCER HILO
        new HiloConThread('a', numero).start();
    }

    // Al principio, antes de ejecutar, pensaba que saldrían en orden, pero lo
    // cierto es que cada uno se ejecutó sin un orden, es decir, no sigue el orden
    // del main. No sale siempreen el mismo orden.
    // Si en vez de .start() hago el run(), entonces si se ejecutan en orden.
}
