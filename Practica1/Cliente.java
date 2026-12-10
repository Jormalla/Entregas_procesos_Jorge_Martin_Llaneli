package Practica1;

import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable {
    private String tipoAlimento;
    private static final int CANTIDAD_MAXIMA = 4;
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
        System.out.println(
                "Cliente " + idCliente + ": Decide comer " + cantidadAlimentoQueQuiere + " " + tipoAlimento + "s");
    }

    // Método que simula la decisión de coger pizzas del mostrador
    private void cogerPizzas() throws InterruptedException {
        while (cantidadQueTiene < cantidadAlimentoQueQuiere) {
            Semaforo.semaforoPizza.acquire();
            int faltan = cantidadAlimentoQueQuiere - cantidadQueTiene;
            // Hay de sobra
            if (VariablesComunes.pizzasMostrador >= faltan) {
                System.out.println(
                        "Cliente " + idCliente + ": Cogiendo las pizzas del mostrador ... (no le falta ninguna)");
                cantidadQueTiene = cantidadAlimentoQueQuiere;
                VariablesComunes.pizzasMostrador -= faltan;
                VariablesComunes.pizzasVendidas += faltan;
                Semaforo.semaforoPizza.release();
                // Faltan en el mostrador - coge lo que puede - espera 10 segundos
            } else {
                cantidadQueTiene += VariablesComunes.pizzasMostrador;
                VariablesComunes.pizzasVendidas += VariablesComunes.pizzasMostrador;
                System.out.println("Cliente " + idCliente + ": Cogiendo las pizzas del mostrador ... ( "
                        + cantidadQueTiene + " de " + cantidadAlimentoQueQuiere + ")");
                VariablesComunes.pizzasMostrador = 0;
                System.out.println("Cliente " + idCliente + ": Saliendo de la cola y esperando 10 segundos ...");
                Semaforo.semaforoPizza.release();
                Thread.sleep(10000);
            }
        }
    }

    // Método que simula la decisión de coger bocadillos del mostrador
    private void cogerBocadillos() throws InterruptedException {
        while (cantidadQueTiene < cantidadAlimentoQueQuiere) {
            Semaforo.semaforoBocadillos.acquire();
            int faltan = cantidadAlimentoQueQuiere - cantidadQueTiene;
            // Hay de sobra
            if (VariablesComunes.bocadillosMostrador >= faltan) {
                System.out.println(
                        "Cliente " + idCliente + ": Cogiendo los bocadillos del mostrador ... (no le falta ninguna)");
                cantidadQueTiene = cantidadAlimentoQueQuiere;
                VariablesComunes.bocadillosMostrador -= faltan;
                VariablesComunes.bocadillosVendidos += faltan;
                Semaforo.semaforoBocadillos.release();
                // Faltan en el mostrador - coge lo que puede - espera 10 segundos
            } else {
                cantidadQueTiene += VariablesComunes.bocadillosMostrador;
                VariablesComunes.bocadillosVendidos += VariablesComunes.bocadillosMostrador;
                System.out.println("Cliente " + idCliente + ": Cogiendo los bocadillos del mostrador ... ( "
                        + cantidadQueTiene + " de " + cantidadAlimentoQueQuiere + ")");
                VariablesComunes.bocadillosMostrador = 0;
                System.out.println("Cliente " + idCliente + ": Saliendo de la cola y esperando 10 segundos ...");
                Semaforo.semaforoBocadillos.release();
                Thread.sleep(10000);
            }
        }
    }

    // Simula el pago en la caja
    private void pagarEnCaja() throws InterruptedException {
        int cantidadAPagar = 0;
        if (tipoAlimento.equals("pizza")) {
            cantidadAPagar = cantidadQueTiene * VariablesComunes.PRECIO_PIZZAS;
        } else {
            cantidadAPagar = cantidadQueTiene * VariablesComunes.PRECIO_BOCADILLOS;
        }
        Semaforo.semaforoCaja.acquire();
        VariablesComunes.caja += cantidadAPagar;
        Semaforo.semaforoCaja.release();
        System.out.println("Cliente " + idCliente + ": PAGANDO EN CAJA " + cantidadAPagar + " EUROS");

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
            pagarEnCaja();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
