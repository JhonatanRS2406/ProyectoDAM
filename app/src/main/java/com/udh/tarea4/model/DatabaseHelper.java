package com.udh.tarea4.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "tarea4.db";
    private static final int VERSION_BD = 1;

    private static final String TABLA_TARJETAS = "tarjetas";
    private static final String COL_ID = "id_item";
    private static final String COL_TERMINO = "termino_delantero";
    private static final String COL_SIGNIFICADO = "significado_dorso";
    private static final String COL_IDIOMA = "idioma_destino";
    private static final String COL_CATEGORIA = "categoria_mazo";
    private static final String COL_NIVEL = "nivel_requerido";
    private static final String COL_TRANSCRIPCION = "transcripcion_audio";
    private static final String COL_EJEMPLO = "ejemplo_uso";
    private static final String COL_INTERVALO = "intervalo_dias";
    private static final String COL_FACILIDAD = "facilidad";
    private static final String COL_REPETICIONES = "repeticiones";

    public DatabaseHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String crearTabla = "CREATE TABLE " + TABLA_TARJETAS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TERMINO + " TEXT NOT NULL, " +
                COL_SIGNIFICADO + " TEXT NOT NULL, " +
                COL_IDIOMA + " TEXT NOT NULL, " +
                COL_CATEGORIA + " TEXT NOT NULL, " +
                COL_NIVEL + " TEXT NOT NULL, " +
                COL_TRANSCRIPCION + " TEXT, " +
                COL_EJEMPLO + " TEXT, " +
                COL_INTERVALO + " INTEGER DEFAULT 0, " +
                COL_FACILIDAD + " REAL DEFAULT 2.5, " +
                COL_REPETICIONES + " INTEGER DEFAULT 0)";
        db.execSQL(crearTabla);


        for (TarjetaMemoria t : MazoDataProvider.obtenerTarjetasEjemplo()) {
            db.insert(TABLA_TARJETAS, null, construirValores(t));
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_TARJETAS);
        onCreate(db);
    }

    private ContentValues construirValores(TarjetaMemoria tarjeta) {
        ContentValues values = new ContentValues();
        values.put(COL_TERMINO, tarjeta.getTerminoDelantero());
        values.put(COL_SIGNIFICADO, tarjeta.getSignificadoDorso());
        values.put(COL_IDIOMA, tarjeta.getIdiomaDestino());
        values.put(COL_CATEGORIA, tarjeta.getCategoriaMazo());
        values.put(COL_NIVEL, tarjeta.getNivelRequerido());
        values.put(COL_TRANSCRIPCION, tarjeta.getTranscripcionAudio());
        values.put(COL_EJEMPLO, tarjeta.getEjemploUso());
        values.put(COL_INTERVALO, tarjeta.getIntervaloDias());
        values.put(COL_FACILIDAD, tarjeta.getFacilidad());
        values.put(COL_REPETICIONES, tarjeta.getRepeticiones());
        return values;
    }

    public long insertarTarjeta(TarjetaMemoria tarjeta) {
        SQLiteDatabase db = this.getWritableDatabase();
        long id = db.insert(TABLA_TARJETAS, null, construirValores(tarjeta));
        db.close();
        return id;
    }

    public List<TarjetaMemoria> obtenerTodasLasTarjetas() {
        List<TarjetaMemoria> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLA_TARJETAS, null, null, null, null, null, COL_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                TarjetaMemoria tarjeta = new TarjetaMemoria(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TERMINO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SIGNIFICADO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_IDIOMA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORIA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NIVEL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANSCRIPCION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_EJEMPLO))
                );
                tarjeta.setIntervaloDias(cursor.getInt(cursor.getColumnIndexOrThrow(COL_INTERVALO)));
                tarjeta.setFacilidad(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_FACILIDAD)));
                tarjeta.setRepeticiones(cursor.getInt(cursor.getColumnIndexOrThrow(COL_REPETICIONES)));

                lista.add(tarjeta);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarProgresoSrs(int idItem, int nuevoIntervalo, double nuevaFacilidad, int nuevasRepeticiones) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_INTERVALO, nuevoIntervalo);
        values.put(COL_FACILIDAD, nuevaFacilidad);
        values.put(COL_REPETICIONES, nuevasRepeticiones);

        int filas = db.update(TABLA_TARJETAS, values, COL_ID + " = ?", new String[]{String.valueOf(idItem)});
        db.close();
        return filas > 0;
    }

    public int contarTarjetas() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLA_TARJETAS, null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }
    public int contarTarjetasNuevas() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLA_TARJETAS + " WHERE " + COL_INTERVALO + " = 0", null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public int contarTarjetasDominadas() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLA_TARJETAS + " WHERE " + COL_INTERVALO + " >= 4", null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public boolean actualizarTarjeta(TarjetaMemoria tarjeta) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TERMINO, tarjeta.getTerminoDelantero());
        values.put(COL_SIGNIFICADO, tarjeta.getSignificadoDorso());
        values.put(COL_IDIOMA, tarjeta.getIdiomaDestino());
        values.put(COL_CATEGORIA, tarjeta.getCategoriaMazo());
        values.put(COL_NIVEL, tarjeta.getNivelRequerido());
        values.put(COL_TRANSCRIPCION, tarjeta.getTranscripcionAudio());
        values.put(COL_EJEMPLO, tarjeta.getEjemploUso());

        int filas = db.update(TABLA_TARJETAS, values, COL_ID + " = ?",
                new String[]{String.valueOf(tarjeta.getIdItem())});
        db.close();
        return filas > 0;
    }

    public boolean eliminarTarjeta(int idItem) {
        SQLiteDatabase db = this.getWritableDatabase();
        int filas = db.delete(TABLA_TARJETAS, COL_ID + " = ?",
                new String[]{String.valueOf(idItem)});
        db.close();
        return filas > 0;
    }
}