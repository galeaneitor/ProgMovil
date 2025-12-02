package com.incade.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/*Adaptador para mostrar la lista de autos en un RecyclerView Conecta los datos de la lista con los elementos visuales*/
public class AutoAdapter extends RecyclerView.Adapter<AutoAdapter.AutoViewHolder> {

    private List<Auto> listaAutos;  // Lista de autos a mostrar
    private OnAutoClickListener listener;

    /*Interfaz para manejar el evento cuando se presiona el botón eliminar*/
    public interface OnAutoClickListener {
        void onEliminarClick(Auto auto, int position);
    }

    /*Constructor del adaptador listaAutos Lista de autos a mostrar listener Listener para manejar los clicks en eliminar*/
    public AutoAdapter(List<Auto> listaAutos, OnAutoClickListener listener) {
        this.listaAutos = listaAutos;
        this.listener = listener;
    }

    /**
     este metodo se llama cuando el recyclerview necesita crear una nueva tarjeta de auto
     solo se ejecuta las primeras veces, luego recicla las vistas existentes
     */

    @NonNull
    @Override
    public AutoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // crea la vista desde el layout item_auto.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_auto, parent, false);
        return new AutoViewHolder(view);
    }

    /*vincula los datos de un auto con la vista en una posición específica*/
    @Override
    public void onBindViewHolder(@NonNull AutoViewHolder holder, int position) {
        // obtiene el auto en la posición actual
        Auto auto = listaAutos.get(position);

        // configura el texto de marca y modelo
        holder.tvMarcaModelo.setText(auto.getMarca() + " " + auto.getModelo());

        // configura el texto de detalles (año y motor)
        holder.tvDetalles.setText("Año: " + auto.getAnio() + " | Motor: " + auto.getMotor());


        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("es", "AR"));
        holder.tvPrecio.setText(formato.format(auto.getPrecio()));

        // Configura el evento click del botón eliminar
        holder.btnEliminar.setOnClickListener(v -> {
            if (listener != null) {
                // Notifica al listener que se presionó eliminar
                listener.onEliminarClick(auto, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return listaAutos.size();
    }


    public void eliminarItem(int position) {
        // Remueve el auto de la lista
        listaAutos.remove(position);


        notifyItemRemoved(position);


        notifyItemRangeChanged(position, listaAutos.size());
    }

    /**
     viewHolder que contiene las referencias a las vistas de cada item
     esto mejora el rendimiento al no tener que buscar las vistas cada vez
     */
    static class AutoViewHolder extends RecyclerView.ViewHolder {
        TextView tvMarcaModelo, tvDetalles, tvPrecio;  // TextViews para mostrar info
        Button btnEliminar;  // Botón para eliminar

        /**
         Constructor del ViewHolder
         itemView La vista del item
         */
        public AutoViewHolder(@NonNull View itemView) {
            super(itemView);
            // Conecta las variables con los elementos del layout
            tvMarcaModelo = itemView.findViewById(R.id.tvMarcaModelo);
            tvDetalles = itemView.findViewById(R.id.tvDetalles);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}