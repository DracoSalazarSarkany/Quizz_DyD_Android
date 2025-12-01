package com.example.quizz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;


public class DataBaseHelper extends SQLiteOpenHelper {

    String nombre = "";

    String puntuacion = "";

    private static final String DATABASE_NAME = "DBPuntuaciones.db";

    private static final int DATABASE_VERSION= 3;

    // ====== Esquema de la tabla ======
    private static final String TBL_RANKING = "Ranking";

    private static final String COL_ID= "_id";

    private static final String COL_NOMBRE= "nombre";

    private static final String COL_PUNTUACION= "puntuacion";

    // === Sentencia SQL para crear la tabla ===
    private static final String SQL_CREATE =
            "CREATE TABLE " + TBL_RANKING + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_NOMBRE + " TEXT , " +
                    COL_PUNTUACION + " INTEGER" +
                    ")";

    public DataBaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(SQL_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TBL_RANKING);
        onCreate(sqLiteDatabase);
    }

    // Método para insertar un nuevo jugador con su puntuación
    public void insertarJugador(String nombre, int puntuacion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(COL_NOMBRE, nombre);
        valores.put(COL_PUNTUACION, puntuacion);
        db.insert(TBL_RANKING, null, valores);  // Inserta el jugador en la tabla
        db.close();
    }


    // metodo boolean existeNombre pasamos nombre
    public boolean existeNombre (String nombre){
        SQLiteDatabase sqLiteDatabase = getReadableDatabase();
        String where = COL_NOMBRE + " = " + nombre;

        try(Cursor c=sqLiteDatabase.query(
                TBL_RANKING, new String[]{COL_ID}, where, null, null, null, null, "1")){
            return c.moveToFirst();
        }

    }

    // Método para obtener la mejor puntuación de un jugador
    public int obtenerMejorPuntuacion(String nombre) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;

        try {
            // Construimos la consulta SQL
            String query = "SELECT * FROM " + TBL_RANKING + " WHERE " + COL_NOMBRE + " = ? ORDER BY " + COL_PUNTUACION + " DESC LIMIT 1";

            // Ejecutamos la consulta
            cursor = db.rawQuery(query, new String[]{nombre});

            // Verificamos si el cursor tiene datos y movemos el puntero al primer registro
            if (cursor != null && cursor.moveToFirst()) {
                // Intentamos obtener el índice de la columna 'puntuacion'
                int columnIndex = cursor.getColumnIndex(COL_PUNTUACION);

                // Si la columna existe (el índice no es -1)
                if (columnIndex != -1) {
                    // Obtenemos la puntuación de la columna
                    int puntuacion = cursor.getInt(columnIndex);
                    return puntuacion;
                } else {
                    // Si no se encuentra la columna 'puntuacion', registramos el error y devolvemos 0
                    return 0;
                }
            } else {
                // Si no se encuentra ningún resultado en el cursor, devolvemos 0
                return 0;
            }
        } catch (Exception e) {
            // Capturamos cualquier excepción y mostramos el error
            e.printStackTrace();
            return 0;
        } finally {
            // Cerramos el cursor y la base de datos
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
    }

    // Este método DEBE SER AÑADIDO a tu clase DataBaseHelper.java
    public Cursor getRankingResults() {
        SQLiteDatabase db = this.getReadableDatabase();

        // Consulta SQL para seleccionar todos los jugadores, ordenados por puntuación (descendente)
        String orderBy = COL_PUNTUACION + " DESC, " + COL_NOMBRE + " ASC"; // Ordena por puntuación, y por nombre alfabético para desempates

        // Columnas que queremos obtener: ID, NOMBRE, PUNTUACION
        String[] columns = {COL_ID, COL_NOMBRE, COL_PUNTUACION};

        // La consulta: SELECT id, nombre, puntuacion FROM Ranking ORDER BY puntuacion DESC, nombre ASC
        Cursor cursor = db.query(
                TBL_RANKING,
                columns,
                null, // selection
                null, // selectionArgs
                null, // groupBy
                null, // having
                orderBy // orderBy
        );

        // Nota: La base de datos no se cierra aquí, ya que el CursorAdapter la mantendrá abierta
        // El cursor debe ser cerrado por la actividad (en onDestroy) o por el RankingAdapter.
        return cursor;
    }

}
