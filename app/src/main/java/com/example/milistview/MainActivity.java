package com.example.milistview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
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
    private boolean esInvitado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.lista);
        textoInfo = findViewById(R.id.textoInfo);
        textoInfo.setText("TOCA UNA OPCIÓN");

        // 🔹 Recibir si es invitado o no
        Intent intentRecibido = getIntent();
        esInvitado = intentRecibido.getBooleanExtra("invitado", false);

        // 🔹 Botón Salir (funciona para ambos modos)
        Button btnSalir = findViewById(R.id.btnSalir);
        btnSalir.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // 🔸 Cargar los datos de la lista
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
                TextView tDatos = view.findViewById(R.id.texto_datos);
                ImageView img = view.findViewById(R.id.imagen);
                RadioButton rb = view.findViewById(R.id.boton);

                tTitulo.setText(e.get_textoTitulo());
                tDatos.setText(e.get_textoContenido());
                img.setImageResource(e.get_idImagen());
                rb.setChecked(e.get_checkBox1());

                // 👉 Solo si NO es invitado se puede abrir DetalleActivity
                if (!esInvitado) {
                    view.setOnClickListener(v -> {
                        Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                        intent.putExtra("imagen", e.get_idImagen());
                        intent.putExtra("titulo", e.get_textoTitulo());

                        String descripcion = "";

                        switch (e.get_textoTitulo()) {
                            case "Akagami":
                                descripcion = "Akagami Shanks es uno de los Cuatro Emperadores del mar. Es el capitán de la tripulación del pelirrojo y conocido por su fuerza y honor.";
                                break;
                            case "Luffy":
                                descripcion = "Monkey D. Luffy es el protagonista de One Piece. Sueña con convertirse en el Rey de los Piratas y es capitán de los Sombrero de Paja.";
                                break;
                            case "Shirohige":
                                descripcion = "Edward Newgate, conocido como Shirohige (Barbablanca), fue uno de los piratas más poderosos del mundo, considerado el 'hombre más fuerte del mundo'.";
                                break;
                            case "Gobierno mundial":
                                descripcion = "El Gobierno Mundial es la organización política que controla gran parte del mundo en One Piece, incluyendo la Marina y los Siete Señores de la Guerra del Mar.";
                                break;
                            case "Marine":
                                descripcion = "La Marina es la fuerza militar principal del Gobierno Mundial. Su objetivo es mantener el orden en los mares y combatir a los piratas.";
                                break;
                            case "Kurohige":
                                descripcion = "Marshall D. Teach, conocido como Kurohige (Barbanegra), es un temido pirata que logró obtener dos frutas del diablo. Es uno de los actuales Cuatro Emperadores.";
                                break;
                        }

                        intent.putExtra("descripcion", descripcion);
                        startActivity(intent);
                    });
                } else {
                    view.setOnClickListener(null); // 🚫 No hacer nada si es invitado
                }

                // RadioButton (funciona igual)
                rb.setOnClickListener(v -> {
                    for (Encapsulador it : datos) it.set_checkBox1(false);
                    e.set_checkBox1(true);

                    if (radioButton_pulsado != null && radioButton_pulsado != rb) {
                        radioButton_pulsado.setChecked(false);
                    }
                    radioButton_pulsado = rb;

                    textoInfo.setText("MARCADA UNA OPCIÓN");
                    notifyDataSetChanged();
                });
            }
        });
    }
}
