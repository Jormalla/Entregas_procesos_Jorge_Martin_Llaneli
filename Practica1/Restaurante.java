package Practica1;

import java.util.Scanner;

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

    public static void main(String[] args) {
        final int PRECIO_PIZZAS = 12;
        final int PRECIO_BOCADILLOS = 6;
        final int CANTIDAD_MAXIMA = 5;
        
        Scanner scanner = new Scanner(System.in);
        // Pide los datos
        int cantidadClientes = pideNumeroEnteroPositivo("Introduce el número de clientes",
                "¡ERROR! Debes ingresar un número positivo", scanner);
        
        
    }
}
