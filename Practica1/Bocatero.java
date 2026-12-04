package Practica1;

public class Bocatero implements Runnable {
    public Bocatero() {

    }

    private void cortarPan() throws InterruptedException {
        System.out.println("Bocatero: Cortando pan ...");
        Thread.sleep(1000);
    }

    private void ponerMayonesa() throws InterruptedException {
        System.out.println("Bocatero: Poniendo mayonesa ...");
        Thread.sleep(1000);
    }

    private void ponerRestoIngredientes() throws InterruptedException {
        System.out.println("Bocatero: Poniendo el resto de ingredientes ...");
        Thread.sleep(2000);
    }

    private void envolverBocadillo() throws InterruptedException {
        System.out.println("Bocatero: Envolviendo bocadillo ...");
        Thread.sleep(3000);
    }

    @Override
    public void run() {
        while (VariablesComunes.restauranteAbierto) {
            try {
                cortarPan();
                ponerMayonesa();
                ponerRestoIngredientes();
                envolverBocadillo();
                System.out.println("Bocatero: BOCADILLO TERMINADO");
                Semaforo.semaforoBocadillos.acquire();
                VariablesComunes.bocadillosMostrador++;
                Semaforo.semaforoBocadillos.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
