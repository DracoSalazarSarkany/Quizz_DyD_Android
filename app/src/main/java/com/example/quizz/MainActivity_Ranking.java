package com.example.quizz;

import android.content.Intent;
import android.database.Cursor;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity_Ranking extends AppCompatActivity {

    private ListView listViewRanking;
    private Button btnReinicio;
    private DataBaseHelper dbHelper;
    private RankingAdapter rankingAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_ranking);

        // Inicialización de componentes y base de datos
        listViewRanking = findViewById(R.id.listViewRanking);
        btnReinicio = findViewById(R.id.btnReinicio);
        dbHelper = new DataBaseHelper(this);

        // 1. Cargar y mostrar el ranking
        cargarRanking();

        // 2. Configurar el botón de Reinicio
        btnReinicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reiniciar el progreso y puntuación del jugador actual (usa SharedPreferences de Jugador)
                Jugador.reiniciarProgreso(MainActivity_Ranking.this);

                // Navegar a la pantalla principal o de inicio del Quizz
                Intent intent = new Intent(MainActivity_Ranking.this, MainActivity_Principal.class);
                // Usamos FLAG_ACTIVITY_CLEAR_TOP para limpiar la pila de actividades
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish(); // Finaliza esta actividad de Ranking
            }
        });
    }

    private void cargarRanking() {
        // Llama al nuevo método del DataBaseHelper para obtener los resultados ordenados
        Cursor cursor = dbHelper.getRankingResults();

        if (cursor == null || cursor.getCount() == 0) {
            // Manejar caso donde no hay datos
            Toast.makeText(this, "El ranking está vacío.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Si ya hay un adapter, lo cerramos
        if (rankingAdapter != null) {
            rankingAdapter.changeCursor(cursor);
        } else {
            // Crea e inicializa el adaptador
            rankingAdapter = new RankingAdapter(this, cursor);
            listViewRanking.setAdapter(rankingAdapter);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Cierra el cursor del adaptador cuando la actividad se destruye
        if (rankingAdapter != null && rankingAdapter.getCursor() != null) {
            rankingAdapter.getCursor().close();
        }
    }
}