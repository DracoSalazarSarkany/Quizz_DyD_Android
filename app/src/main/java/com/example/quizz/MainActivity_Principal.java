package com.example.quizz;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity_Principal extends AppCompatActivity {

    private DataBaseHelper db;

    EditText etNombre;

    Button btnsiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Reiniciamos el proceso para que no se vayan sumando puntos cada vez que se ponga el mismo nombre
        Jugador.reiniciarProgreso(this);

        etNombre = findViewById(R.id.nombre);
        btnsiguiente = findViewById(R.id.siguiente);
        db = new DataBaseHelper(this);

        String nombreGuardado = Jugador.cargarNombre(this);
        if (!nombreGuardado.isEmpty()) {
            etNombre.setText(nombreGuardado);
        }


        btnsiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nombreJugador = etNombre.getText().toString().trim();

                if (nombreJugador.isEmpty()) {
                    Toast.makeText(MainActivity_Principal.this, "Por favor, introduce tu nombre para empezar.", Toast.LENGTH_SHORT).show();
                    return; // Detiene la navegación
                }

                Jugador.guardarNombre(MainActivity_Principal.this, nombreJugador);

                Intent intent = new Intent(MainActivity_Principal.this, MainActivity_pregunta1.class);
                startActivity(intent);
            }
        });

    }


}