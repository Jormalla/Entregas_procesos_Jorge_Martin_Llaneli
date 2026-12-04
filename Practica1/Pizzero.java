package Practica1;

public class Pizzero implements Runnable {

    public Pizzero() {

    }

    private void estirarMasa() throws InterruptedException {
        Thread.sleep(2000);
    }

    private void ponerIngredientes() throws InterruptedException {
        Thread.sleep(1000);
    }

    private void cocinar() throws InterruptedException {
        Thread.sleep(5000);
    }

    @Override
    public void run() {
        try {
            estirarMasa();
            ponerIngredientes();
            cocinar();
            VariablesComunes.pizzasMostrador++;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
