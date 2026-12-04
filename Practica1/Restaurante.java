package Practica1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Restaurante {
    /**
     * FUNCIÓN PARA IMPRIMIR POR PANTALLA UN MENSAJE DE SEGUIDO
     * 
     * @param mensajeAMostrar Mensaje que se imprime por pantalla
     */
    public static void console(String mensajeAMostrar) {
        System.out.print(mensajeAMostrar);
    }

    /**
     * FUNCIÓN PARA IMPRIMIR POR PANTALLA EN LA SIGUIENTE LINEA
     * 
     * @param mensajeAMostrar Mensaje que se imprime por pantalla
     */
    public static void consoleLn(String mensajeAMostrar) {
        System.out.println(mensajeAMostrar);
    }

    /**
     * FUNCIÓN PARA PEDIR UN NÚMERO ENTERO Y COMPROBAR QUE LO INTRODUCIDO SEA UN
     * NÚMERO ENTERO
     * 
     * @param mensajeInput Mensaje de petición
     * @param mensajeError Mensaje que se lanza en caso de que no haya introducido
     *                     correctamente lo que se pide
     * @param scanner      Objeto scanner para leer lo introducido
     * @return Devuelve el número entero ingresado.
     */
    public static int pideNumeroEntero(String mensajeInput,
            String mensajeError, Scanner scanner) {
        boolean noEsEntero = true;
        int numeroEntero = 0;
        do {
            try {
                noEsEntero = false;
                console(mensajeInput);
                numeroEntero = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {
                noEsEntero = true;
                consoleLn(mensajeError);
            }
        } while (noEsEntero);
        return numeroEntero;
    }

    /**
     * MÉTODO NUMERO POSITIVO ENTERO
     * Este método permite hacer una petición de un número int y hará un control de
     * errores que repetirá hasta que el número ingresado sea positivo.
     * 
     * @param mensajeInput Mensaje que le aparecerá al usuario para la petición.
     * @param mensajeError Mensaje de error en caso de introducir incorrectamente
     *                     los datos.
     * @param scanner      Objeto de tipo scanner que registrará lo introducido por
     *                     el usuario.
     * @return Devuelve el número entero positivo
     */
    public static int pideNumeroEnteroPositivo(String mensajeInput, String mensajeError, Scanner scanner) {
        int numeroAComprobar;
        do {
            numeroAComprobar = pideNumeroEntero(mensajeInput, mensajeError, scanner);
            if (numeroAComprobar <= 0) {
                consoleLn(mensajeError);
            }
        } while (numeroAComprobar <= 0);

        return numeroAComprobar;
    }

    public static void main(String[] args) throws InterruptedException {

        Semaforo.semaforoBocadillos = new Semaphore(1);
        Semaforo.semaforoCaja = new Semaphore(1);
        Semaforo.semaforoPizza = new Semaphore(1);
        Semaforo.semaforoCierreRestaurante = new Semaphore(1);

        Scanner scanner = new Scanner(System.in);
        // Pide los datos
        int cantidadClientes = pideNumeroEnteroPositivo("Introduce el número de clientes: ",
                "¡ERROR! Debes ingresar un número positivo", scanner);

        scanner.close();

        // Cocineros
        Thread hiloBocatero = new Thread(new Bocatero());
        Thread hiloPizzero = new Thread(new Pizzero());
        hiloBocatero.start();
        hiloPizzero.start();

        // Clientes
        List<Thread> hilosClientes = new ArrayList<>();
        for (int i = 0; i < cantidadClientes; i++) {
            Thread hiloCliente = new Thread(new Cliente());
            hiloCliente.start();
            hilosClientes.add(hiloCliente);
        }

        // Esperar a los clientes
        for (Thread hilo : hilosClientes) {
            hilo.join();
        }

        // Cerrar el restaurante antes de interrumpir
        VariablesComunes.restauranteAbierto = false;

        // Despertar a los cocineros por si están bloqueados en un acquire() o un
        // sleep()
        hiloPizzero.interrupt();
        hiloBocatero.interrupt();

        // Esperar a que terminen los cocineros
        hiloPizzero.join();
        hiloBocatero.join();

        // Muestra el resultado
        System.out.println("CAJA: " + VariablesComunes.caja + " €");
        System.out.println("PIZZAS VENDIDAS: " + VariablesComunes.pizzasVendidas);
        System.out.println("BOCADILLOS VENDIDOS: " + VariablesComunes.bocadillosVendidos);

    }
}
