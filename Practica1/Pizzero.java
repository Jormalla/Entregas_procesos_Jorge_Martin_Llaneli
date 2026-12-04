package Practica1;

public class Pizzero implements Runnable {

    public Pizzero() {

    }

    public void estirarMasa() throws InterruptedException {
        Thread.sleep(2000);
    }

    public void ponerIngredientes() throws InterruptedException {
        Thread.sleep(1000);
    }

    public void cocinar() throws InterruptedException {
        Thread.sleep(5000);
    }

    @Override
    public void run() {
        try {
            VariablesComunes.semaforoPizzas.acquire();
            estirarMasa();
            ponerIngredientes();
            cocinar();
            VariablesComunes.semaforoPizzas.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
