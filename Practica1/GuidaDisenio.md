# Guía de diseño - Práctica Restaurante (Semáforos)

## 1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?

* **Hilos que tenemos:**
  * **1 hilo `Pizzero`** (hace pizzas todo el rato).
  * **1 hilo `Bocatero`** (hace bocadillos todo el rato).
  * **`N` hilos `Cliente`** (el número que meta el usuario por teclado al principio).
* **Quién crea y quién espera:**
  * Los crea y los arranca (`start()`) todos el **`main` de la clase `Restaurante`**.
  * El `main` tiene que esperar a que terminen **todos los clientes** haciendo `join()` a cada uno. Cuando ya no queda ningún cliente dentro, el `main` cierra el restaurante y espera también a que los dos cocineros acaben lo que estaban haciendo (`join()` al pizzero y al bocatero) antes de sacar por pantalla el resumen del día.

---

## 2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.

Todas estas variables las vamos a poner en la clase `Restaurante` para que las vean todos los hilos:

| Variable | Tipo | Quién la lee | Quién la modifica |
| :--- | :--- | :--- | :--- |
| `pizzasDisponibles` | `int` | `Cliente` | `Pizzero` (suma 1) y `Cliente` (resta las que coge) |
| `bocadillosDisponibles` | `int` | `Cliente` | `Bocatero` (suma 1) y `Cliente` (resta los que coge) |
| `pizzasVendidas` | `int` | `Restaurante` (al final) | `Cliente` (suma las que compra) |
| `bocadillosVendidos` | `int` | `Restaurante` (al final) | `Cliente` (suma los que compra) |
| `ingresos` | `int` | `Restaurante` (al final) | `Cliente` (suma lo que paga) |
| `abierto` | `boolean` | `Pizzero` y `Bocatero` | `Restaurante` (el `main` lo pone a `false` al cerrar) |

---

## 3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?

Vamos a usar **3 semáforos**, todos inicializados a **`1`** (para que solo pase un hilo a la vez):

1. **`semaforoPizzas = new Semaphore(1)`**: Controla el mostrador de las pizzas (`pizzasDisponibles`). Así no se pisan el pizzero al dejar una pizza y un cliente al cogerla, ni dos clientes cogiendo a la vez.
2. **`semaforoBocadillos = new Semaphore(1)`**: Igual que el anterior pero para el mostrador de bocadillos (`bocadillosDisponibles`). Lo separamos del de pizzas para que un cliente pueda coger bocadillos mientras otro coge pizzas sin bloquearse entre ellos.
3. **`semaforoCaja = new Semaphore(1)`**: Protege las variables de recaudación (`pizzasVendidas`, `bocadillosVendidos` e `ingresos`) cuando los clientes van a pagar, para que no se pierda dinero si dos clientes pagan justo en el mismo milisegundo.

---

## 4. Escribid el `run()` del cliente en pseudocódigo y marcad dónde va cada `acquire()` y cada `release()`

```text
run() {
    // 1. Elige qué quiere y cuánto (entre 1 y 4)
    tipo = aleatorio(PIZZA o BOCADILLO)
    cantidadQuiere = aleatorio(1..4)
    cantidadTiene = 0

    // Tarda 10 segundos en pensarlo
    sleep(10000)

    // 2. Bucle hasta conseguir todo lo que quiere
    mientras (cantidadTiene < cantidadQuiere) {
        faltan = cantidadQuiere - cantidadTiene

        si (tipo == PIZZA) {
            semPizzas.acquire() // <--- PIDE TURNO EN EL MOSTRADOR DE PIZZAS
            si (pizzasDisponibles > 0) {
                coge = min(faltan, pizzasDisponibles)
                pizzasDisponibles = pizzasDisponibles - coge
                cantidadTiene = cantidadTiene + coge
            }
            semPizzas.release() // <--- SUELTA EL MOSTRADOR DE PIZZAS
        } si no {
            semBocadillos.acquire() // <--- PIDE TURNO EN EL MOSTRADOR DE BOCADILLOS
            si (bocadillosDisponibles > 0) {
                coge = min(faltan, bocadillosDisponibles)
                bocadillosDisponibles = bocadillosDisponibles - coge
                cantidadTiene = cantidadTiene + coge
            }
            semBocadillos.release() // <--- SUELTA EL MOSTRADOR DE BOCADILLOS
        }

        // Si todavía no tiene todas, espera 10 segundos a que hagan más
        si (cantidadTiene < cantidadQuiere) {
            sleep(10000)
        }
    }

    // 3. Ya tiene todo, pasa a pagar
    semCaja.acquire() // <--- ENTRA A LA CAJA
    si (tipo == PIZZA) {
        pizzasVendidas = pizzasVendidas + cantidadQuiere
        dineroRecaudado = dineroRecaudado + (cantidadQuiere * 12)
    } si no {
        bocadillosVendidos = bocadillosVendidos + cantidadQuiere
        dineroRecaudado = dineroRecaudado + (cantidadQuiere * 6)
    }
    semCaja.release() // <--- SALE DE LA CAJA

    imprimir("Me voy del restaurante")
}
```

---

## 5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar el mostrador? ¿Qué pasaría en el otro caso?

* Lo hace **después de soltar el mostrador** (es decir, después de hacer el `release()`).
* **Si lo hiciera antes** (metiendo el `sleep(10000)` antes del `release()`), el cliente se quedaría bloqueando el mostrador durante 10 segundos enteros. Como tiene el semáforo pillado, **el cocinero no podría entrar a dejar comida nueva** ni ningún otro cliente podría mirar si hay algo, así que se quedaría todo parado 10 segundos sin sentido.

---

## 6. ¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?

* **Cómo se entera:** El pizzero tiene un bucle `while (restaurante.isAbierto())`. En cuanto esa variable booleana (`abierto`) cambia a `false`, termina la pizza que estuviera haciendo en ese momento, sale del `while` y acaba su ejecución.
* **Cuándo y quién lo cierra:** Lo cierra el **`main` de `Restaurante`** justo **después de que acaben todos los clientes** (cuando pasan todos los `join()` de los hilos `Cliente`).
