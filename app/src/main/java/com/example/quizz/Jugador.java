package com.example.quizz;

import android.content.Context;
import android.content.SharedPreferences;

public class Jugador {

    private static String nombre ="";

    // Nombre del archivo de preferencias
    private static final String ARCHIVO_PREFERENCIAS = "preferencias_app";
    private static final String CLAVE_PROGRESO = "progreso";
    private static final String CLAVE_PUNTUACION = "puntuacion"; // Nueva clave para la puntuación

    private static final String CLAVE_NOMBRE = "nombre_jugador";

    // 1. Método para guardar el nombre en SharedPreferences
    public static void guardarNombre(Context contexto, String nombreJugador) {
        // Asignamos a la variable estática (memoria)
        Jugador.nombre = nombreJugador;

        // Guardamos en SharedPreferences (persistencia)
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferencias.edit();
        editor.putString(CLAVE_NOMBRE, nombreJugador);
        editor.apply();
    }

    // 2. Método para cargar el nombre desde SharedPreferences
    public static String cargarNombre(Context contexto) {
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        // Lee el nombre guardado. Si no existe, devuelve una cadena vacía ("").
        String nombreGuardado = preferencias.getString(CLAVE_NOMBRE, "");

        // Sincroniza la variable estática con el valor persistente
        Jugador.nombre = nombreGuardado;

        return nombreGuardado;
    }
    public static void setNombre(String nuevoNombre){
        Jugador.nombre = nuevoNombre;
    }

    public static String getNombre(){
        return nombre;
    }

    // Método para obtener el progreso guardado en las preferencias
    public static int obtenerProgreso(Context contexto) {
        // Obtener las preferencias en modo privado
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        // Devolver el valor guardado del progreso
        return preferencias.getInt(CLAVE_PROGRESO, 0);
    }

    // Método para guardar el progreso en las preferencias
    public static void guardarProgreso(Context contexto, int progreso) {
        // Obtener las preferencias en modo privado
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        // Editor para editar el archivo de preferencias
        SharedPreferences.Editor editor = preferencias.edit();
        // Guardar el valor del progreso
        editor.putInt(CLAVE_PROGRESO, progreso);
        // Aplicar los cambios
        editor.apply();
    }

    // Método para guardar la puntuación (incrementar la puntuación)
    public static void guardarPuntuacion(Context contexto, int puntuacion) {
        // Obtener las preferencias en modo privado
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        // Editor para editar el archivo de preferencias
        SharedPreferences.Editor editor = preferencias.edit();
        // Guardar el valor de la puntuación
        editor.putInt(CLAVE_PUNTUACION, puntuacion);
        // Aplicar los cambios
        editor.apply();
    }

    // Obtener la puntuación total
    public static int obtenerPuntuacion(Context contexto) {
        // Obtener las preferencias en modo privado
        SharedPreferences preferencias = contexto.getSharedPreferences(ARCHIVO_PREFERENCIAS, Context.MODE_PRIVATE);
        // Devolver la puntuación guardada o 0 si no se ha guardado una puntuación
        return preferencias.getInt(CLAVE_PUNTUACION, 0);
    }

    // Método para reiniciar el progreso y la puntuación
    public static void reiniciarProgreso(Context contexto) {
        // Reiniciamos tanto el progreso como la puntuación
        guardarProgreso(contexto, 0);
        guardarPuntuacion(contexto, 0);
    }





}
