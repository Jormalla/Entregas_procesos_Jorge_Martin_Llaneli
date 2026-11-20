package ActividadHuelga;

class HiloPing implements Runnable{
    String ping;

    HiloPing(String ping){
        this.ping = ping;
    }

    @Override
    public void run() {
        ProcessBuilder procesoPing = new ProcessBuilder("ping", "-n", "1", ping);
        procesoPing.inheritIO();
        try {
            Process p = procesoPing.start();
            p.waitFor();
        } catch (Exception e) {
            System.err.println("¡ERROR! El comando no existe");
        }
        
    }

}


public class Actividad {
    
    public static void main(String[] args) {
        // Primer hilo
        HiloPing tarea1 = new HiloPing("8.8.8.8");
        Thread hilo1 = new Thread(tarea1);

        // Segundo hilo
        HiloPing tarea2 = new HiloPing("1.1.1.1");
        Thread hilo2 = new Thread(tarea2);

        // Tercer hilo
        HiloPing tarea3 = new HiloPing("9.9.9.9");
        Thread hilo3 = new Thread(tarea3);

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}
