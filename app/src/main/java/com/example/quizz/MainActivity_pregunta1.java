package com.example.quizz;

import android.content.Intent;
import android.media.MediaPlayer;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity_pregunta1 extends AppCompatActivity {

    private RadioGroup opciones;
    private Button botonSiguiente;
    private ProgressBar barraProgreso;

    private MediaPlayer sonido;
    private int respuestaCorrecta = R.id.radioCorrecta;

    private int puntuacion ; // Variable para llevar el seguimiento de la puntuación

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_pregunta1);

        // Inicializar componentes
        opciones = findViewById(R.id.radioGroupRespuestas);
        botonSiguiente = findViewById(R.id.siguiente2);
        barraProgreso = findViewById(R.id.progressBar);

        // 1. CARGAR PUNTUACIÓN INICIAL
        puntuacion = Jugador.obtenerPuntuacion(this);

        // 2. FIJAR PROGRESO A 20% (Pregunta 1)
        final int PROGRESO_ACTUAL = 20;
        Jugador.guardarProgreso(this, PROGRESO_ACTUAL); // Guardar 20% para la siguiente carga
        barraProgreso.setProgress(PROGRESO_ACTUAL); // Muestra 20% al iniciar la actividad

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
            public void onClick(View view) {
                // pilla la opción elegida
                int selectedId = opciones.getCheckedRadioButtonId();

                if (selectedId != -1) {
                    // Verificar si la opción seleccionada es la correcta
                    if (selectedId == respuestaCorrecta) {
                        // Respuesta correcta, incrementamos la puntuación
                        puntuacion++;
                        Toast.makeText(MainActivity_pregunta1.this, "¡Respuesta Correcta!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity_pregunta1.this, "Respuesta Incorrecta", Toast.LENGTH_SHORT).show();
                    }

                    // Guardar la puntuación
                    Jugador.guardarPuntuacion(MainActivity_pregunta1.this, puntuacion);

                    // Pasar a la siguiente activity
                    Intent intent = new Intent(MainActivity_pregunta1.this, MainActivity_pregunta2.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity_pregunta1.this, "Por favor, selecciona una respuesta", Toast.LENGTH_SHORT).show();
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