package com.incade.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Nombre de la base de datos
    public static final String DATABASE_NAME = "AutosDB";
    public static final int DATABASE_VERSION = 1;

    // Nombre de la tabla
    public static final String TABLE_AUTOS = "autos";

    // Nombres de las columnas
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_MARCA = "marca";
    public static final String COLUMN_MODELO = "modelo";
    public static final String COLUMN_ANIO = "anio";
    public static final String COLUMN_MOTOR = "motor";
    public static final String COLUMN_PRECIO = "precio";

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // este metodo se ejecuta cuando se crea la base de datos por primera vez
    @Override
    public void onCreate(SQLiteDatabase db) {
        // SQL para crear la tabla
        String CREATE_TABLE = "CREATE TABLE " + TABLE_AUTOS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_MARCA + " TEXT, "
                + COLUMN_MODELO + " TEXT, "
                + COLUMN_ANIO + " INTEGER, "
                + COLUMN_MOTOR + " TEXT, "
                + COLUMN_PRECIO + " REAL)";

        db.execSQL(CREATE_TABLE);
    }

    // este metodo se ejecuta cuando se actualiza la versión de la base de datos
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Eliminar la tabla si existe y crearla de nuevo
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AUTOS);
        onCreate(db);
    }

    // metodo para insertar un auto en la base de datos
    public boolean insertarAuto(String marca, String modelo, int anio, String motor, double precio) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        // estos son los valores a insertar
        values.put(COLUMN_MARCA, marca);
        values.put(COLUMN_MODELO, modelo);
        values.put(COLUMN_ANIO, anio);
        values.put(COLUMN_MOTOR, motor);
        values.put(COLUMN_PRECIO, precio);

        // se insertan los datos
        long result = db.insert(TABLE_AUTOS, null, values);
        db.close();

        // si result es -1 significa que fallo la insercion
        return result != -1;
    }

    // metodo para obtener todos los autos
    public Cursor obtenerTodosLosAutos() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_AUTOS + " ORDER BY id DESC", null);
    }

    // metodo para eliminar un auto por ID
    public boolean eliminarAuto(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_AUTOS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }
}