# Guía de diseño - Práctica Restaurante (Semáforos)

## 1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?

* **Hilos que hay:**
  * **1 hilo `Pizzero`**, que hace pizzas mientras el restaurante está abierto.
  * **1 hilo `Bocatero`**, que hace bocadillos mientras el restaurante está abierto.
  * **`N` hilos `Cliente`**, tantos como el número que se mete por teclado al principio.
* **Quién los crea y quién espera:**
  * Los crea y los arranca todos el `main` de la clase `Restaurante`. Primero arranca a los dos cocineros y luego a los clientes.
  * El `main` espera a que terminen todos los clientes con `join()`. Cuando han acabado, cierra el restaurante y espera con `join()` al pizzero y al bocatero. Al final enseña por pantalla la caja, las pizzas vendidas y los bocadillos vendidos.
  * Los clientes no esperan a nadie, solo compiten por el mostrador con los cocineros y con los otros clientes.

---

## 2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.

Están todas en la clase `VariablesComunes`:

| Variable | Quién la lee | Quién la modifica |
| :--- | :--- | :--- |
| `pizzasMostrador` | `Cliente` | `Pizzero` (suma 1 cuando termina una pizza) y `Cliente` (resta las que coge) |
| `bocadillosMostrador` | `Cliente` | `Bocatero` (suma 1 cuando termina un bocadillo) y `Cliente` (resta los que coge) |
| `pizzasVendidas` | `Restaurante` (al final) | `Cliente` (suma las pizzas que coge) |
| `bocadillosVendidos` | `Restaurante` (al final) | `Cliente` (suma los bocadillos que coge) |
| `caja` | `Restaurante` (al final) | `Cliente` (suma lo que paga) |
| `restauranteAbierto` | `Pizzero` y `Bocatero` | `Restaurante` (el `main` la pone a `false` al cerrar) |

Los precios `PRECIO_PIZZAS` y `PRECIO_BOCADILLOS` son constantes, así que solo se leen.

---

## 3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?

Necesitamos **2 semáforos**, los dos con valor inicial **1** para que solo pueda entrar un hilo cada vez:

1. **`semaforoPizza`**: protege el mostrador de las pizzas `pizzasMostrador` y `pizzasVendidas`. Así el pizzero y los clientes no se pisan al dejar y coger pizzas.
2. **`semaforoBocadillos`**: protege el mostrador de los bocadillos `bocadillosMostrador` y `bocadillosVendidos`. Lo separamos del de pizzas para que un cliente pueda coger un bocadillo mientras otro coge una pizza sin tener que esperarse (es decir, hay 2 mostradores, uno para pizzas y otro para bocadillos).

La caja no tiene semáforo.

---

## 4. Escribid el `run()` del cliente en pseudocódigo y marcad dónde va cada `acquire()` y cada `release()`

```text
run() {
    // Decide qué quiere y cuánto (de 1 a 5)
    tipo = pizza o bocadillo (al azar)
    cantidadQuiere = número al azar entre 1 y 5
    cantidadTiene = 0
    esperar 10 segundos (decidiendo)

    // Coger la comida del mostrador
    mientras (cantidadTiene < cantidadQuiere) {
        semaforo.acquire() <- entra al mostrador (el de pizzas o el de los bocadillos)
        faltan = cantidadQuiere - cantidadTiene

        si (hay en el mostrador >= faltan) {
            // Hay de sobra, coge lo que le falta
            quita faltan del mostrador
            suma faltan a vendidos
            cantidadTiene = cantidadQuiere
            semaforo.release() // <- sale del mostrador
        } si no {
            // No hay suficiente, coge lo que haya
            cantidadTiene = cantidadTiene + lo que hay en el mostrador
            suma lo que ha cogido a vendidos
            mostrador = 0
            semaforo.release() // <- sale del mostrador
            esperar 10 segundos
    }

    // Pagar
    si (tipo == pizza) caja = caja + cantidadTiene * PRECIO_PIZZAS
    si no caja = caja + cantidadTiene * PRECIO_BOCADILLOS
}
```

---

## 5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar el mostrador? ¿Qué pasaría en el otro caso?

Espera **después de soltar el mostrador**, es decir, después del `release()`, ya que si esperara **antes** de soltarlo, se quedaría 10 segundos con el semáforo cogido. Mientras tanto el cocinero no podría dejar comida nueva y los demás clientes tampoco podrían entrar al mostrador, así que se quedaría todo parado. Y encima, si el cliente está esperando comida, el cocinero es el único que puede hacer que le llegue, así que no tiene sentido que lo bloquee.

---

## 6. ¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?

El pizzero tiene un `while (VariablesComunes.restauranteAbierto)`. Mira la variable cada vez que empieza una pizza. Cuando pasa a `false`, termina la pizza que estaba haciendo, la deja en el mostrador, sale del bucle y acaba.

Lo cierra el `main` de `Restaurante` cuando han terminado todos los clientes (después de todos los `join()` de los clientes). Después hace `join()` al pizzero y al bocatero para esperar a que acaben.
