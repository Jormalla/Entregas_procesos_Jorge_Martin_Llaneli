package UD2EjerciciosThreadRunable;
class HiloSumaThread extends Thread{
    int numero;

    HiloSumaThread(int numero, String nombreHilo){
        super(nombreHilo);
        this.numero = numero;
    }

    public void run(){
        int sumatoria = 0;
        for (int i = 0; i <= numero; i++) {
            sumatoria += i;
        }
        System.out.println("Suma calculada por el hilo " + getName() + ": " + sumatoria);
    }
}

public class SumasThread {
    public static void main(String[] args) {
        // PRIMER HILO
        new HiloSumaThread(24, "primero").start();
        // SEGUNDO HILO
        new HiloSumaThread(34, "segundo").start();
        // TERCER HILO
        new HiloSumaThread(14, "tercero").start();
    }

    // De nuevo los resultados salen en orden aleatorio, y los resultados son correctos.
    // Ninguna suma sale mal porque cada hilo trabaja con sus propias variables independientes y no comparten memoria entre sí. 
    // Aunque tienen una memoria compartida que es la del main
    // Sin el nomnbre, escribe algo como Thread-0 (osea el número de hilo)
}
