package UD2EjerciciosThreadRunable;
class TareaSumaRunnable implements Runnable {
    int numero;
    TareaSumaRunnable(int numero){
        this.numero = numero;
    }
    @Override
    public void run() {
        int sumatoria = 0;
        for (int i = 0; i <= numero; i++) {
            sumatoria += i;
        }
        System.out.println("Suma calculada por el hilo " + Thread.currentThread().getName() + ": " + sumatoria);
    }
    
}
public class SumasRunnable {
    public static void main(String[] args) {
        // PRIMER HILO
        TareaSumaRunnable tarea1 = new TareaSumaRunnable(24);
        Thread hilo1 = new Thread(tarea1, "primero");
        hilo1.start();

        // SEGUNDO HILO
        TareaSumaRunnable tarea2 = new TareaSumaRunnable(34);
        Thread hilo2 = new Thread(tarea2, "segundo");
        hilo2.start();
        // TERCER HILO
        TareaSumaRunnable tarea3 = new TareaSumaRunnable(14);
        Thread hilo3 = new Thread(tarea3, "tercero");
        hilo3.start();
    }

    // De nuevo los resultados salen en orden aleatorio, y los resultados son correctos.
    // Ninguna suma sale mal porque cada hilo trabaja con sus propias variables independientes y no comparten memoria entre sí. 
    // Aunque tienen una memoria compartida que es la del main
    // Sin el nomnbre, escribe algo como Thread-0 (osea el número de hilo)
}
