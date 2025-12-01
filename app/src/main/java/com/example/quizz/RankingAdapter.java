package com.example.quizz;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.TextView;

/**
 * Adaptador personalizado para enlazar los datos de la base de datos (Cursor)
 * con la vista de cada elemento del ranking (item_ranking.xml).
 */
public class RankingAdapter extends CursorAdapter {

    // Nombres de las columnas que usaremos (deben coincidir con DataBaseHelper)
    // NOTA IMPORTANTE: Asumimos que has corregido en DataBaseHelper
    // COL_NOMBRE a "nombre" y COL_PUNTUACION a "puntuacion".
    private static final String COL_NOMBRE = "nombre";
    private static final String COL_PUNTUACION = "puntuacion";

    public RankingAdapter(Context context, Cursor cursor) {
        super(context, cursor, 0);
    }

    /**
     * Hace el 'inflate' (carga) de una nueva vista para un ítem de la lista.
     * Solo se llama cuando ListView necesita crear una nueva fila.
     */
    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        // Inflamos el layout item_ranking.xml
        return LayoutInflater.from(context).inflate(R.layout.item_ranking, parent, false);
    }

    /**
     * Enlaza los datos del Cursor a la vista de un ítem existente o recién creado.
     * Se llama para cada elemento visible en la lista.
     */
    @Override
    public void bindView(View view, Context context, Cursor cursor) {
        // Obtenemos las referencias a los TextViews definidos en item_ranking.xml
        TextView textViewPlayerName = view.findViewById(R.id.textViewPlayerName);
        TextView textViewPlayerScore = view.findViewById(R.id.textViewPlayerScore);

        // 1. Obtener la posición (la posición en el cursor, que va de 0 a N, más 1)
        int posicion = cursor.getPosition() + 1;

        // 2. Obtener los índices de las columnas y los valores del Cursor
        int nameIndex = cursor.getColumnIndex(COL_NOMBRE);
        int scoreIndex = cursor.getColumnIndex(COL_PUNTUACION);

        // Verificamos si las columnas existen antes de leer
        String nombre = (nameIndex != -1) ? cursor.getString(nameIndex) : "Error Nombre";
        int puntuacion = (scoreIndex != -1) ? cursor.getInt(scoreIndex) : 0;

        // 3. Establecer el texto
        textViewPlayerName.setText(posicion + ". " + nombre);
        textViewPlayerScore.setText(puntuacion + " pts");

        // 4. Estilo Opcional: Resaltar los 3 primeros lugares
        int colorNegro = context.getResources().getColor(android.R.color.black);
        int colorGrisOscuro = context.getResources().getColor(android.R.color.darker_gray);

        if (posicion == 1) {
            // Primer lugar: Dorado/Naranja oscuro
            textViewPlayerName.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
            textViewPlayerScore.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
            textViewPlayerName.setTextSize(20f);
        } else if (posicion == 2) {
            // Segundo lugar: Plata/Azul oscuro
            textViewPlayerName.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
            textViewPlayerScore.setTextColor(colorGrisOscuro);
            textViewPlayerName.setTextSize(18f);
        } else if (posicion == 3) {
            // Tercer lugar: Bronce/Verde oscuro
            textViewPlayerName.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
            textViewPlayerScore.setTextColor(colorGrisOscuro);
            textViewPlayerName.setTextSize(18f);
        } else {
            // Lugares siguientes: Estilo normal
            textViewPlayerName.setTextColor(colorNegro);
            textViewPlayerScore.setTextColor(colorGrisOscuro);
            textViewPlayerName.setTextSize(18f);
        }
    }
}
