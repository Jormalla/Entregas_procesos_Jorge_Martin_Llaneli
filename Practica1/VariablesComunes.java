package Practica1;

import java.util.concurrent.Semaphore;

public class VariablesComunes {
    public static final int PRECIO_PIZZAS = 12;
    public static final int PRECIO_BOCADILLOS = 6;
    public static Semaphore semaforoRestauranteAbierto;
    public static Semaphore semaforoPizzas;
    public static Semaphore semaforoBocadillos;
    public static int pizzasHechas = 0;
    public static int bocadillosHechos = 0;
    public static int ingresos = 0;
    public static int cantidadClientes;
}
