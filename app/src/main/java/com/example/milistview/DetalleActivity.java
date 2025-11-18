package com.example.milistview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        ImageView imagen = findViewById(R.id.imagenDetalle);
        TextView titulo = findViewById(R.id.tituloDetalle);
        TextView descripcion = findViewById(R.id.descripcionDetalle);
        Button btnVolver = findViewById(R.id.btnVolver);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int imagenRes = extras.getInt("imagen");
            String tituloStr = extras.getString("titulo");
            String descStr = extras.getString("descripcion");

            imagen.setImageResource(imagenRes);
            titulo.setText(tituloStr);
            descripcion.setText(descStr);
        }

        // Acción del botón Volver
        btnVolver.setOnClickListener(v -> {
            // Regresa a la pantalla anterior (lista de banderas)
            finish();
        });
    }
}
