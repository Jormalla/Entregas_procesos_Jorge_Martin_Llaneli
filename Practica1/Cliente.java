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

    private void cogerProductoElegido() throws InterruptedException {
        int alimentosCogidos = 0;
        // ====== PIZZA =======
        if (tipoAlimento.equals("pizza")) {
            System.out.println("Cliente " + idCliente + ": Cogiendo pizzas ...");

            while (cantidadAlimento != 0) {
                if (VariablesComunes.pizzasMostrador >= cantidadAlimento) {
                    VariablesComunes.pizzasMostrador -= cantidadAlimento;
                    VariablesComunes.pizzasVendidas += cantidadAlimento;
                    alimentosCogidos += cantidadAlimento;
                    cantidadAlimento = 0;
                } else {
                    cantidadAlimento -= VariablesComunes.pizzasMostrador;
                    alimentosCogidos += VariablesComunes.pizzasMostrador;
                    VariablesComunes.pizzasVendidas += VariablesComunes.pizzasMostrador;
                    VariablesComunes.pizzasMostrador = 0;
                    Thread.sleep(10000);
                }
            }
            cantidadAPagar = alimentosCogidos * VariablesComunes.PRECIO_PIZZAS;

            // ====== BOCADILLO ========
        } else {
            System.out.println("Cliente " + idCliente + ": Cogiendo bocadillos ...");
            while (cantidadAlimento != 0) {
                if (VariablesComunes.bocadillosMostrador >= cantidadAlimento) {
                    VariablesComunes.bocadillosMostrador -= cantidadAlimento;
                    VariablesComunes.bocadillosVendidos += cantidadAlimento;
                    alimentosCogidos += cantidadAlimento;
                    cantidadAlimento = 0;
                } else {
                    cantidadAlimento -= VariablesComunes.bocadillosMostrador;
                    alimentosCogidos += VariablesComunes.bocadillosMostrador;
                    VariablesComunes.bocadillosVendidos += VariablesComunes.bocadillosMostrador;
                    VariablesComunes.bocadillosMostrador = 0;
                    Thread.sleep(10000);
                }
            }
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
