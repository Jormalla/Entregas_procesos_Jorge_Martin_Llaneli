package ActividadHuelga;

import java.util.ArrayList;
import java.util.List;

class HiloPingSecuencial implements Runnable {
    List<String> listaPings;

    // Constructor de hilo secuencial -> String var -> esto lo que hace es que me permita introducir tantos parametros (del mismo tipo) como desee sin especificarlo
    HiloPingSecuencial(String... pings) {
        List<String> lista = new ArrayList<>();
        for (String ping : pings) {
            lista.add(ping);
        }

        this.listaPings = lista;
    }

    // Método que crea un proceso ping
    void crearProceso(String pingALanzar) throws Exception {
        ProcessBuilder procesoPing = new ProcessBuilder("ping", "-n", "1", pingALanzar);
        procesoPing.inheritIO();
        Process p = procesoPing.start();
        p.waitFor();
    }

    // Método que crea varios procesos ping
    void crearVariosProcesos(List<String> listaDePings) throws Exception{
        for (String ping : listaDePings) {
            crearProceso(ping);
        }
    }

    // Método run que ejecuta el hilo
    @Override
    public void run() {
        try {
            crearVariosProcesos(listaPings);
        } catch (Exception e) {
            System.err.println("¡ERROR! 1 o más pings son incorrectos");
        }
    }

}

public class Actividad1Hilo {

    public static void main(String[] args) {
        // Primer hilo
        HiloPingSecuencial tarea = new HiloPingSecuencial("8.8.8.8", "9.9.9.9", "1.1.1.1", "6.6.6.6");
        Thread hilo = new Thread(tarea);
        hilo.start();

    }
}
