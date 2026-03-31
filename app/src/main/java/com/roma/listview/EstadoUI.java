package com.roma.listview;

import android.view.View;
import java.util.List;

public abstract class EstadoUI {
    
    // Cada estado sabe como debe verse la pantalla (UI)
    public abstract int getVisibilidadCarga();
    public abstract int getVisibilidadLista();

    public static class EstadoCargando extends EstadoUI {
        @Override public int getVisibilidadCarga() { return View.VISIBLE; }
        @Override public int getVisibilidadLista() { return View.GONE; }
    }
    
    public static class EstadoError extends EstadoUI {
        @Override public int getVisibilidadCarga() { return View.GONE; }
        @Override public int getVisibilidadLista() { return View.GONE; }
    }
    
    public static class EstadoExito extends EstadoUI {
        private List<Propiedad> lista;
        public EstadoExito(List<Propiedad> lista) { this.lista = lista; }
        public List<Propiedad> getLista() { return lista; }

        @Override public int getVisibilidadCarga() { return View.GONE; }
        @Override public int getVisibilidadLista() { return View.VISIBLE; }
    }
}
