package com.example.aeropuerto2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.aeropuerto2.model.RegistroHuella;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RegistrosAdapter extends RecyclerView.Adapter<RegistrosAdapter.RegistroViewHolder> {
    private List<RegistroHuella> registros = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", new Locale("es", "ES"));

    @NonNull
    @Override
    public RegistroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);
        return new RegistroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RegistroViewHolder holder, int position) {
        RegistroHuella registro = registros.get(position);
        String nombreCompleto = String.format("%s %s", registro.getNombre(), registro.getApellido());
        holder.nombreCompletoText.setText(nombreCompleto);
        holder.nacionalidadText.setText(String.format("Nacionalidad: %s", registro.getNacionalidad()));
        holder.pasaporteText.setText(String.format("Pasaporte: %s", registro.getNumeroPasaporte()));
        holder.fechaText.setText(String.format("Fecha: %s", dateFormat.format(new Date(registro.getFechaRegistro()))));
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }

    public void setRegistros(List<RegistroHuella> registros) {
        this.registros = registros;
        notifyDataSetChanged();
    }

    static class RegistroViewHolder extends RecyclerView.ViewHolder {
        final TextView nombreCompletoText;
        final TextView nacionalidadText;
        final TextView pasaporteText;
        final TextView fechaText;

        RegistroViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreCompletoText = itemView.findViewById(R.id.nombreCompletoText);
            nacionalidadText = itemView.findViewById(R.id.nacionalidadText);
            pasaporteText = itemView.findViewById(R.id.pasaporteText);
            fechaText = itemView.findViewById(R.id.fechaText);
        }
    }
}
