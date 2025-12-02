package com.incade.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class RegistroAutoActivity extends AppCompatActivity {

    private TextInputEditText etMarca, etModelo, etAnio, etMotor, etPrecio;
    private Button btnGuardar;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Permite que el contenido se dibuje entodo el ancho de la pantalla
        EdgeToEdge.enable(this);
        //se conecta esta Activity con el archivo XML que tiene el diseño (la UI)
        setContentView(R.layout.activity_registro_auto);
        //ajusta el padding para que la UI no se esconda detras de la barra de navegacion del celu
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializa la base de datos
        dbHelper = new DatabaseHelper(this);

        // conecta los campos con el XML
        etMarca = findViewById(R.id.etMarca);
        etModelo = findViewById(R.id.etModelo);
        etAnio = findViewById(R.id.etAnio);
        etMotor = findViewById(R.id.etMotor);
        etPrecio = findViewById(R.id.etPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);

        // configura el boton guardar
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarAuto();
            }
        });
        Button btnVerLista = findViewById(R.id.btnVerLista);
        btnVerLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegistroAutoActivity.this, ListaAutosActivity.class);
                startActivity(intent);
            }
        });
    }

    private void guardarAuto() {
        // obtiene los valores de los campos
        String marca = etMarca.getText().toString().trim();
        String modelo = etModelo.getText().toString().trim();
        String anioStr = etAnio.getText().toString().trim();
        String motor = etMotor.getText().toString().trim();
        String precioStr = etPrecio.getText().toString().trim();

        // valida que no esten vacíos
        if (marca.isEmpty() || modelo.isEmpty() || anioStr.isEmpty() || motor.isEmpty() || precioStr.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // convierte año y precio a numeros
        int anio = Integer.parseInt(anioStr);
        double precio = Double.parseDouble(precioStr);

        // inserta en la base de datos
        boolean insertado = dbHelper.insertarAuto(marca, modelo, anio, motor, precio);

        if (insertado) {
            Toast.makeText(this, "Auto guardado exitosamente!", Toast.LENGTH_SHORT).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al guardar el auto", Toast.LENGTH_SHORT).show();
        }
    }


    private void limpiarCampos() {
        etMarca.setText("");
        etModelo.setText("");
        etAnio.setText("");
        etMotor.setText("");
        etPrecio.setText("");
    }
}