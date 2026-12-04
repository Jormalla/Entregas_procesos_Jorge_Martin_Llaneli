package Practica1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable {
    private String tipoAlimento;
    private final int CANTIDAD_MAXIMA = 5;
    private final int CANTIDAD_MINIMA = 1;
    private int cantidadAlimento;
    private int cantidadAPagar;
    Semaphore semaforo;
    private static int numeroCliente = 0;
    private int idCliente;

    public Cliente() {
        numeroCliente++;
        this.idCliente = numeroCliente;
    }

    private void decidirQueComer() throws InterruptedException {
        tipoAlimento = ThreadLocalRandom.current().nextBoolean() ? "pizza" : "bocadillo";
        cantidadAlimento = (int) (Math.random() * CANTIDAD_MAXIMA) + CANTIDAD_MINIMA;
        System.out.println("Cliente " + idCliente + ": Decidiendo que comer ...");
        Thread.sleep(10000);
    }

    private void calcularSemaforo() {
        if (tipoAlimento.equals("pizza")) {
            semaforo = Semaforo.semaforoPizza;
        } else {
            semaforo = Semaforo.semaforoBocadillos;
        }
    }

    private int cogerAlimento(int cantidadMostrador, int contadorVendidas) throws InterruptedException {
        int alimentosCogidos = 0;
        while (cantidadAlimento != 0) {
            if (cantidadMostrador >= cantidadAlimento) {
                cantidadMostrador -= cantidadAlimento;
                contadorVendidas += cantidadAlimento;
                alimentosCogidos += cantidadAlimento;
                cantidadAlimento = 0;
            } else {
                cantidadAlimento -= cantidadMostrador;
                alimentosCogidos += cantidadMostrador;
                contadorVendidas += cantidadMostrador;
                cantidadMostrador = 0;
                Thread.sleep(10000);
            }
        }

        return alimentosCogidos;
    }

    private void cogerProductoElegido() throws InterruptedException {
        // ====== PIZZA =======
        if (tipoAlimento.equals("pizza")) {
            System.out.println("Cliente " + idCliente + ": Cogiendo pizzas ...");
            int alimentosCogidos = cogerAlimento(VariablesComunes.pizzasMostrador, VariablesComunes.pizzasVendidas);
            cantidadAPagar = alimentosCogidos * VariablesComunes.PRECIO_PIZZAS;

            // ====== BOCADILLO ========
        } else {
            System.out.println("Cliente " + idCliente + ": Cogiendo bocadillos ...");
            int alimentosCogidos = cogerAlimento(VariablesComunes.bocadillosMostrador,
                    VariablesComunes.bocadillosVendidos);
            cantidadAPagar = alimentosCogidos * VariablesComunes.PRECIO_BOCADILLOS;

        }
    }

    private void pagarEnCaja() {
        System.out.println("Cliente " + idCliente + ": PAGANDO EN CAJA");
        VariablesComunes.caja += cantidadAPagar;
    }

    @Override
    public void run() {
        try {
            decidirQueComer();
            calcularSemaforo();
            semaforo.acquire();
            System.out.println("Cliente " + idCliente + ": Bloquea " + tipoAlimento);
            cogerProductoElegido();
            semaforo.release();
            System.out.println("Cliente " + idCliente + ": Desbloquea " + tipoAlimento);
            Semaforo.semaforoCaja.acquire();
            System.out.println("Cliente " + idCliente + ": Bloquea CAJA");
            pagarEnCaja();
            Semaforo.semaforoCaja.release();
            System.out.println("Cliente " + idCliente + ": desbloquea CAJA");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
