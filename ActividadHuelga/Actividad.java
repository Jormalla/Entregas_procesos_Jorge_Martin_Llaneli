package ActividadHuelga;

import java.io.IOException;

class HiloPingSecuencial implements Runnable{
    String ping;

    HiloPingSecuencial(String ping){
        this.ping = ping;
    }

    @Override
    public void run() {
        ProcessBuilder procesoPing = new ProcessBuilder("cmd", "ping", ping);
        
        try {
            procesoPing.start();
        } catch (IOException e) {
            System.err.println("¡ERROR! El comando no existe");
        }
        
    }

}


public class Actividad {
    
    public static void main(String[] args) {
        // Primer hilo
        HiloPingSecuencial tarea1 = new HiloPingSecuencial("8.8.8.8");
        Thread hilo1 = new Thread(tarea1);

        // Segundo hilo
        HiloPingSecuencial tarea2 = new HiloPingSecuencial("1.1.1.1");
        Thread hilo2 = new Thread(tarea2);

        // Tercer hilo
        HiloPingSecuencial tarea3 = new HiloPingSecuencial("9.9.9.9");
        Thread hilo3 = new Thread(tarea3);

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}
