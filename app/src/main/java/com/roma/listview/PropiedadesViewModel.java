package com.roma.listview;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class PropiedadesViewModel extends ViewModel {

    private MutableLiveData<EstadoUI> estadoUI = new MutableLiveData<>();
    public LiveData<EstadoUI> getEstadoUI() { return estadoUI; }

    private MutableLiveData<List<Propiedad>> listaPropiedades = new MutableLiveData<>();
    public LiveData<List<Propiedad>> getListaPropiedades() { return listaPropiedades; }

    private MutableLiveData<Integer> imagenGrandeVisibilidad = new MutableLiveData<>();
    public LiveData<Integer> getImagenGrandeVisibilidad() { return imagenGrandeVisibilidad; }

    private MutableLiveData<Integer> imagenGrandeResId = new MutableLiveData<>();
    public LiveData<Integer> getImagenGrandeResId() { return imagenGrandeResId; }

    private MutableLiveData<Evento<String>> eventoMensaje = new MutableLiveData<>();
    public LiveData<Evento<String>> getEventoMensaje() { return eventoMensaje; }

    private MutableLiveData<Evento<Boolean>> eventoCerrarApp = new MutableLiveData<>();
    public LiveData<Evento<Boolean>> getEventoCerrarApp() { return eventoCerrarApp; }

    public PropiedadesViewModel() {
        imagenGrandeVisibilidad.setValue(android.view.View.GONE);
        // Inicializamos con una imagen vacia para evitar nulos sin IFs
        imagenGrandeResId.setValue(0); 
        cargarPropiedades();
    }

    public void cargarPropiedades() {
        estadoUI.setValue(new EstadoUI.EstadoCargando());

        new android.os.Handler().postDelayed(() -> {
            List<Propiedad> lista = new ArrayList<>();
            lista.add(new Propiedad("Juana Koslay", 70000.0, R.drawable.casa1));
            lista.add(new Propiedad("Potrero de los funes", 90000.0, R.drawable.casa2));
            lista.add(new Propiedad("San Francisco", 50000.0, R.drawable.casa3));
            lista.add(new Propiedad("Villa Mercedes", 65000.0, R.drawable.casa4));
            lista.add(new Propiedad("Merlo", 85000.0, R.drawable.casa5));
            lista.add(new Propiedad("La Punta", 72000.0, R.drawable.casa6));
            lista.add(new Propiedad("El Volcan", 58000.0, R.drawable.casa7));
            lista.add(new Propiedad("Santa Rosa", 61000.0, R.drawable.casa8));

            listaPropiedades.setValue(lista);
            estadoUI.setValue(new EstadoUI.EstadoExito(lista));
        }, 1000);
    }

    public void alHacerClickEnImagen(int resId) {
        imagenGrandeResId.setValue(resId);
        imagenGrandeVisibilidad.setValue(android.view.View.VISIBLE);
    }

    public void alHacerClickEnCerrarImagen() {
        imagenGrandeVisibilidad.setValue(android.view.View.GONE);
    }

    public void alHacerClickEnPropiedad(Propiedad propiedad) {
        eventoMensaje.setValue(new Evento<>("Viendo: " + propiedad.getNombre()));
    }

    public void alPresionarAtras() {
        if (imagenGrandeVisibilidad.getValue() == android.view.View.VISIBLE) {
            imagenGrandeVisibilidad.setValue(android.view.View.GONE);
        } else {
            eventoCerrarApp.setValue(new Evento<>(true));
        }
    }
}
