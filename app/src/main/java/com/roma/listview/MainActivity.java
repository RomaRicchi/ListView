package com.roma.listview;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.roma.listview.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private PropiedadesViewModel viewModel;
    private PropiedadAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(PropiedadesViewModel.class);

        configurarUI();
        suscribirAObservables();
    }

    private void configurarUI() {
        adaptador = new PropiedadAdapter(this, new ArrayList<>(), viewModel);
        binding.lvPropiedades.setAdapter(adaptador);

        binding.lvPropiedades.setOnItemClickListener((parent, view, position, id) -> {
            viewModel.alHacerClickEnPropiedad(adaptador.getItem(position));
        });

        binding.flContenedorImagenGrande.setOnClickListener(v -> {
            viewModel.alHacerClickEnCerrarImagen();
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                viewModel.alPresionarAtras();
            }
        });
    }

    private void suscribirAObservables() {
        // Observar estado principal (Sin IFs, el estado ya trae la visibilidad)
        viewModel.getEstadoUI().observe(this, estado -> {
            binding.pbCargando.setVisibility(estado.getVisibilidadCarga());
            binding.lvPropiedades.setVisibility(estado.getVisibilidadLista());
        });

        // Observar datos (Separado del estado de visibilidad)
        viewModel.getListaPropiedades().observe(this, lista -> {
            adaptador.clear();
            adaptador.addAll(lista);
            adaptador.notifyDataSetChanged();
        });

        // Observar imagen grande
        viewModel.getImagenGrandeVisibilidad().observe(this, visibilidad -> {
            binding.flContenedorImagenGrande.setVisibility(visibilidad);
        });

        viewModel.getImagenGrandeResId().observe(this, resId -> {
            binding.imgGrande.setImageResource(resId);
        });

        // Eventos de una sola ejecucion (Consumidos directamente sin IFs)
        viewModel.getEventoMensaje().observe(this, evento -> {
            evento.consumir(mensaje -> Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show());
        });

        viewModel.getEventoCerrarApp().observe(this, evento -> {
            evento.consumir(cerrar -> finish());
        });
    }
}
