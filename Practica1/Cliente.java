package Practica1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable {
    private String tipoAlimento;
    private final int CANTIDAD_MAXIMA = 5;
    private final int CANTIDAD_MINIMA = 1;
    private int cantidadAlimentoQueQuiere;
    private int cantidadQueTieneCliente = 0;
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
        cantidadAlimentoQueQuiere = (int) (Math.random() * CANTIDAD_MAXIMA) + CANTIDAD_MINIMA;
        System.out.println("Cliente " + idCliente + ": Decidiendo que comer ...");
        Thread.sleep(10000);
    }

    private void cogerPizzas() throws InterruptedException{
        while (cantidadQueTieneCliente < cantidadAlimentoQueQuiere) {
            Semaforo.semaforoPizza.acquire();
            
        }
    }

    private void cogerBocadillos(){

    }

    private void pagarEnCaja() {
        System.out.println("Cliente " + idCliente + ": PAGANDO EN CAJA");
        VariablesComunes.caja += cantidadAPagar;
    }

    @Override
    public void run() {
        try {
           decidirQueComer();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
