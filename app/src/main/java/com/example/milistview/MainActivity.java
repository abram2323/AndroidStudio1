package com.example.milistview;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lista;
    private TextView textoInfo;

    private final ArrayList<Encapsulador> datos = new ArrayList<>();
    private RadioButton radioButton_pulsado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.lista);
        textoInfo = findViewById(R.id.textoInfo);
        textoInfo.setText("TOCA UNA OPCIÓN");


        datos.add(new Encapsulador(R.drawable.akagami, "Akagami", "Tipo pirata", false));
        datos.add(new Encapsulador(R.drawable.luffy, "Luffy", "Tipo pirata", false));
        datos.add(new Encapsulador(R.drawable.shirohige, "Shirohige", "Tipo pirata", false));
        datos.add(new Encapsulador(R.drawable.gobiernomundial, "Gobierno mundial", "Tipo pirata", false));
        datos.add(new Encapsulador(R.drawable.marine, "Marine", "Tipo marine", false));
        datos.add(new Encapsulador(R.drawable.kurohige, "Kurohige", "Tipo pirata", false));


        lista.setAdapter(new Conectar(this, R.layout.entrada, datos) {
            @Override
            public void onEntrada(Object entrada, View view) {
                Encapsulador e = (Encapsulador) entrada;

                TextView tTitulo = view.findViewById(R.id.texto_titulo);
                TextView tDatos  = view.findViewById(R.id.texto_datos);
                ImageView img    = view.findViewById(R.id.imagen);
                RadioButton rb   = view.findViewById(R.id.boton);

                tTitulo.setText(e.get_textoTitulo());
                tDatos.setText(e.get_textoContenido());
                img.setImageResource(e.get_idImagen());
                rb.setChecked(e.get_checkBox1());

                rb.setOnClickListener(v -> {
                    // dejar uno solo seleccionado
                    for (Encapsulador it : datos) it.set_checkBox1(false);
                    e.set_checkBox1(true);

                    if (radioButton_pulsado != null && radioButton_pulsado != rb) {
                        radioButton_pulsado.setChecked(false);
                    }
                    radioButton_pulsado = rb;

                    textoInfo.setText("MARCADA UNA OPCIÓN");
                    // refresco mínimo para listas cortas de la práctica
                    notifyDataSetChanged();
                });
            }
        });
    }
}