package com.example.quizz;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity_pregunta2 extends AppCompatActivity {

    private RadioGroup opciones;
    private Button botonSiguiente;
    private ProgressBar barraProgreso;
    private MediaPlayer sonido;
    private int respuestaCorrecta = R.id.radioCorrecta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_pregunta2);

        // Inicializar componentes
        opciones = findViewById(R.id.radioGroupRespuestas);
        botonSiguiente = findViewById(R.id.siguiente2);
        barraProgreso = findViewById(R.id.progressBar);

        // Cargar el progreso guardado
        final int PROGRESO_ACTUAL = 40;
        Jugador.guardarProgreso(this, PROGRESO_ACTUAL); // Guardar 40% para la siguiente actividad
        barraProgreso.setProgress(PROGRESO_ACTUAL); // Muestra 40% al iniciar la actividad

        // Determinar el sonido
        sonido = MediaPlayer.create(this, R.raw.boing);

        // Reproducir el sonido
        sonido.start();

        sonido.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                mediaPlayer.release(); // Liberamos los recursos de MediaPlayer
            }
        });

        botonSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = opciones.getCheckedRadioButtonId();

                if (selectedId != -1) {
                    // Verificar si la opción seleccionada es la correcta
                    if (selectedId == respuestaCorrecta) {
                        Toast.makeText(MainActivity_pregunta2.this, "¡Respuesta Correcta!", Toast.LENGTH_SHORT).show();

                        // Respuesta correcta, incrementamos la puntuación
                        int puntuacionActual = Jugador.obtenerPuntuacion(MainActivity_pregunta2.this);
                        Jugador.guardarPuntuacion(MainActivity_pregunta2.this, puntuacionActual + 1);

                    } else {
                        Toast.makeText(MainActivity_pregunta2.this, "Respuesta Incorrecta", Toast.LENGTH_SHORT).show();
                    }



                    // Pasar a la siguiente actividad
                    Intent intent = new Intent(MainActivity_pregunta2.this, MainActivity_pregunta3.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity_pregunta2.this, "Por favor, selecciona una respuesta", Toast.LENGTH_SHORT).show();
                }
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