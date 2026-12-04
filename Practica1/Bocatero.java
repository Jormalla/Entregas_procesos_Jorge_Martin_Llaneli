package Practica1;

public class Bocatero implements Runnable {
    public Bocatero() {

    }

    private void cortarPan() throws InterruptedException {
        Thread.sleep(1000);
    }

    private void ponerMayonesa() throws InterruptedException {
        Thread.sleep(1000);
    }

    private void ponerRestoIngredientes() throws InterruptedException {
        Thread.sleep(2000);
    }

    private void envolverBocadillo() throws InterruptedException {
        Thread.sleep(3000);
    }

    @Override
    public void run() {
        try {
            cortarPan();
            ponerMayonesa();
            ponerRestoIngredientes();
            envolverBocadillo();
            VariablesComunes.bocadillosMostrador++;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
