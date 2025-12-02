package com.incade.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/*Activity que muestra la lista de todos los autos registrados Permite visualizar y eliminar autos de la base de datos*/

public class ListaAutosActivity extends AppCompatActivity {

    // Declaración de variables
    private RecyclerView recyclerView;  // Lista donde se muestran los autos
    private AutoAdapter adapter;
    private List<Auto> listaAutos;
    private DatabaseHelper dbHelper;
    private Button btnVolver;  // Botón para regresar a la pantalla anterior

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Habilita el modo Edge to Edge (pantalla completa)
        EdgeToEdge.enable(this);
        // Establece el layout de esta actividad
        setContentView(R.layout.activity_lista_autos);

        // Ajusta el padding para que el contenido no quede debajo de la barra de estado
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializa el helper de base de datos
        dbHelper = new DatabaseHelper(this);

        // Conecta las variables con los elementos del XML
        recyclerView = findViewById(R.id.recyclerViewAutos);
        btnVolver = findViewById(R.id.btnVolver);


        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        cargarAutos();

        // Configura el botón Volver para cerrar esta pantalla
        btnVolver.setOnClickListener(v -> finish());
    }

    /*metodo que carga todos los autos desde la base de datos y los muestra en el recyclerview*/
    private void cargarAutos() {
        // Crea una nueva lista vacía para almacenar los autos
        listaAutos = new ArrayList<>();

        // Obtiene todos los autos de la base de datos
        Cursor cursor = dbHelper.obtenerTodosLosAutos();

        // Verifica si hay al menos un registro
        if (cursor.moveToFirst()) {
            // Recorre todos los registros de la base de datos
            do {
                // Extrae los datos de cada columna
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID));
                String marca = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MARCA));
                String modelo = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MODELO));
                int anio = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ANIO));
                String motor = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MOTOR));
                double precio = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRECIO));

                // Crea un objeto Auto con los datos y lo agrega a la lista
                listaAutos.add(new Auto(id, marca, modelo, anio, motor, precio));
            } while (cursor.moveToNext());
        }


        cursor.close();

        // crea el adaptador y le pasa la lista de autos y el evento de eliminar
        adapter = new AutoAdapter(listaAutos, (auto, position) -> mostrarDialogoEliminar(auto, position));


        recyclerView.setAdapter(adapter);
    }

    /*Muestra un diálogo de confirmación antes de eliminar un auto */
    private void mostrarDialogoEliminar(Auto auto, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Auto")
                .setMessage("¿Estás seguro de eliminar " + auto.getMarca() + " " + auto.getModelo() + "?")  // Mensaje
                .setPositiveButton("Eliminar", (dialog, which) -> {

                    if (dbHelper.eliminarAuto(auto.getId())) {

                        adapter.eliminarItem(position);
                        Toast.makeText(this, "Auto eliminado", Toast.LENGTH_SHORT).show();
                    } else {

                        Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)  // Si presiona "Cancelar", no hace nada
                .show();
    }
}