package com.roma.listview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.roma.listview.databinding.ItemPropiedadBinding;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PropiedadAdapter extends ArrayAdapter<Propiedad> {

    // Necesitamos el ViewModel para avisar cuando se hace clic en la imagen
    private PropiedadesViewModel viewModel;

    public PropiedadAdapter(@NonNull Context context, @NonNull List<Propiedad> objetos, PropiedadesViewModel viewModel) {
        super(context, 0, objetos);
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public View getView(int posicion, @Nullable View convertView, @NonNull ViewGroup parent) {
        ItemPropiedadBinding binding;

        if (convertView == null) {
            binding = ItemPropiedadBinding.inflate(LayoutInflater.from(getContext()), parent, false);
            convertView = binding.getRoot();
            convertView.setTag(binding);
        } else {
            binding = (ItemPropiedadBinding) convertView.getTag();
        }

        Propiedad propiedad = getItem(posicion);

        if (propiedad != null) {
            binding.tvNombre.setText(propiedad.getNombre());
            
            NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(Locale.US);
            binding.tvPrecio.setText(formatoMoneda.format(propiedad.getPrecio()));
            
            binding.imgPropiedad.setImageResource(propiedad.getImagenResId());

            // Si hacen clic en la imagen, avisamos al ViewModel
            binding.imgPropiedad.setOnClickListener(v -> {
                viewModel.alHacerClickEnImagen(propiedad.getImagenResId());
            });
        }

        return convertView;
    }
}
