package com.example.ac_missensores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {

    private List<SensorItem> sensores;

    public SensorAdapter(List<SensorItem> sensores) {
        this.sensores = sensores;
    }

    @NonNull
    @Override
    public SensorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensores, parent, false);
        return new SensorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorViewHolder holder, int position) {
        SensorItem item = sensores.get(position);
        holder.tvNombre.setText(item.getNombre());
        holder.tvValor1.setText("Fabricante: " + item.getFabricante());
        holder.tvValor2.setText("Tipo: " + item.getTipo());
        holder.tvValor3.setText("Versión: " + item.getVersion());
        holder.tvValor4.setText(""); 
    }



    @Override
    public int getItemCount() {
        return sensores.size();
    }

    public static class SensorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvValor1, tvValor2, tvValor3, tvValor4;

        public SensorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvSensorNombre);
            tvValor1 = itemView.findViewById(R.id.tvValor1);
            tvValor2 = itemView.findViewById(R.id.tvValor2);
            tvValor3 = itemView.findViewById(R.id.tvValor3);
            tvValor4 = itemView.findViewById(R.id.tvValor4);
        }
    }

}
