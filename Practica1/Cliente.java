package Practica1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable {
    private String tipoAlimento;
    private static final int CANTIDAD_MAXIMA = 5;
    private static final int CANTIDAD_MINIMA = 1;
    private int cantidadAlimentoQueQuiere;
    private int cantidadQueTiene = 0;
    private static int numeroClientes = 0;
    private int idCliente;

    public Cliente() {
        numeroClientes++;
        this.idCliente = numeroClientes;
    }

    // Método que simula la decisión de qué comer
    private void decidirQueComer() throws InterruptedException {
        tipoAlimento = ThreadLocalRandom.current().nextBoolean() ? "pizza" : "bocadillo";
        cantidadAlimentoQueQuiere = (int) (Math.random() * CANTIDAD_MAXIMA) + CANTIDAD_MINIMA;
        System.out.println("Cliente " + idCliente + ": Decidiendo que comer ...");
        Thread.sleep(10000);
    }

    // Método que simula la decisión de coger pizzas del mostrador
    private void cogerPizzas() throws InterruptedException {
        while (cantidadQueTiene < cantidadAlimentoQueQuiere) {
            Semaforo.semaforoPizza.acquire();
            // Hay de sobra
            if (VariablesComunes.pizzasMostrador >= cantidadAlimentoQueQuiere) {
                cantidadQueTiene = cantidadAlimentoQueQuiere;
                VariablesComunes.pizzasMostrador -= cantidadAlimentoQueQuiere;
                VariablesComunes.pizzasVendidas += cantidadQueTiene;
                Semaforo.semaforoPizza.release();
                // Faltan en el mostrador - coge lo que puede - espera 10 segundos
            } else {
                cantidadQueTiene += VariablesComunes.pizzasMostrador;
                VariablesComunes.pizzasVendidas += VariablesComunes.pizzasMostrador;
                VariablesComunes.pizzasMostrador = 0;
                Semaforo.semaforoPizza.release();
                Thread.sleep(10000);
            }
        }
    }

    // Método que simula la decisión de coger bocadillos del mostrador
    private void cogerBocadillos() throws InterruptedException {
        while (cantidadQueTiene < cantidadAlimentoQueQuiere) {
            Semaforo.semaforoBocadillos.acquire();
            // Hay de sobra
            if (VariablesComunes.bocadillosMostrador >= cantidadAlimentoQueQuiere) {
                cantidadQueTiene = cantidadAlimentoQueQuiere;
                VariablesComunes.bocadillosMostrador -= cantidadAlimentoQueQuiere;
                VariablesComunes.bocadillosVendidos += cantidadQueTiene;
                Semaforo.semaforoBocadillos.release();
                // Faltan en el mostrador - coge lo que puede - espera 10 segundos
            } else {
                cantidadQueTiene += VariablesComunes.bocadillosMostrador;
                VariablesComunes.bocadillosVendidos += VariablesComunes.bocadillosMostrador;
                VariablesComunes.bocadillosMostrador = 0;
                Semaforo.semaforoBocadillos.release();
                Thread.sleep(10000);
            }
        }
    }

    // Simula el pago en la caja
    private void pagarEnCaja() {
        System.out.println("Cliente " + idCliente + ": PAGANDO EN CAJA");
        if (tipoAlimento.equals("pizza")) {
            VariablesComunes.caja += cantidadQueTiene * VariablesComunes.PRECIO_BOCADILLOS;
        } else {
            VariablesComunes.caja += cantidadQueTiene * VariablesComunes.PRECIO_BOCADILLOS;
        }

    }

    @Override
    public void run() {
        try {
            decidirQueComer();
            if (tipoAlimento.equals("pizza")) {
                cogerPizzas();
            } else {
                cogerBocadillos();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
