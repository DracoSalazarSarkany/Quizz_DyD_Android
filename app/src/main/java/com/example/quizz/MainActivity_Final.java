package com.example.quizz;

import android.content.Intent;
import android.media.MediaPlayer;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity_Final extends AppCompatActivity {

    private TextView resultadoNombre;
    private TextView resultadoPuntuacion;
    private Button btnranking;
    private MediaPlayer sonido; // variable para controlar sonido

    private TextView mensajeMejora;
    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_final);

        // Asociar los TextViews del XML con los de Java
        resultadoNombre = findViewById(R.id.nombre);
        resultadoPuntuacion = findViewById(R.id.puntuacion);
        btnranking = findViewById(R.id.ranking);
        mensajeMejora = findViewById(R.id.mensaje);

        // Inicializar base de datos
        dbHelper = new DataBaseHelper(this);

        // Obtener el nombre del usuario desde la clase Jugador
        String nombre = Jugador.getNombre();

        // Obtener la puntuación final desde la clase Jugador
        int puntuacion = Jugador.obtenerPuntuacion(this);

        // Mostrar el nombre y la puntuación en los TextViews
        resultadoNombre.setText(nombre);
        resultadoPuntuacion.setText(puntuacion + " / 5");

        // Obtener la mejor puntuación previa desde la base de datos
        int mejorPuntuacionPrev = dbHelper.obtenerMejorPuntuacion(nombre);

        if (puntuacion > mejorPuntuacionPrev) {
            // Si la puntuación actual es mejor, actualizar la base de datos
            dbHelper.insertarJugador(nombre, puntuacion);

            // Mostrar mensaje en el TextView
            mensajeMejora.setText("¡Has mejorado tu puntuación!");

        } else {
            // Si no se ha mejorado, mostrar un mensaje genérico
            mensajeMejora.setText("");
        }

        // Determinar el sonido
        sonido = MediaPlayer.create(this, R.raw.victory);


        // Reproducir el sonido
        sonido.start();


        sonido.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
           public void onCompletion(MediaPlayer mediaPlayer) {
              mediaPlayer.release(); // Liberamos los recursos de MediaPlayer
           }
       });

        btnranking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Pasar a la siguiente actividad
                Intent intent = new Intent(MainActivity_Final.this, MainActivity_Ranking.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (sonido != null) {
            sonido.release(); // Liberar recursos si la actividad es destruida
        }
        super.onDestroy();
    }
}