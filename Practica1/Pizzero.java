package Practica1;

public class Pizzero implements Runnable {

    public Pizzero() {

    }

    private void estirarMasa() throws InterruptedException {
        System.out.println("Pizzero: Estirando la masa ...");
        Thread.sleep(2000);
    }

    private void ponerIngredientes() throws InterruptedException {
        System.out.println("Pizzero: Poniendo ingredientes ...");
        Thread.sleep(1000);
    }

    private void cocinar() throws InterruptedException {
        System.out.println("Pizzero: Cocinando pizza...");
        Thread.sleep(5000);
    }

    @Override
    public void run() {
        while (VariablesComunes.restauranteAbierto) {
            try {
                estirarMasa();
                ponerIngredientes();
                cocinar();
                System.out.println("Pizzero: PIZZA TERMINADA");
                Semaforo.semaforoPizza.acquire();
                VariablesComunes.pizzasMostrador++;
                Semaforo.semaforoPizza.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

}
