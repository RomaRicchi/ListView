package com.roma.listview;

import androidx.core.util.Consumer;

/**
 * Clase para manejar eventos de una sola ejecucion.
 * Ayuda a que el Activity no tenga que usar IFs para validar el contenido.
 */
public class Evento<T> {
    private T contenido;
    private boolean manejado = false;

    public Evento(T contenido) {
        this.contenido = contenido;
    }

    /**
     * Ejecuta el bloque de codigo solo si el evento no ha sido manejado.
     * Esto elimina la necesidad de IFs en el Activity.
     */
    public void consumir(Consumer<T> bloque) {
        if (!manejado && contenido != null) {
            manejado = true;
            bloque.accept(contenido);
        }
    }
}
