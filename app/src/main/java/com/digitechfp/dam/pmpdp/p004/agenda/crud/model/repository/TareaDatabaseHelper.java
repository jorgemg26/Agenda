package com.digitechfp.dam.pmpdp.p004.agenda.crud.model.repository;

import android.content.ContentValues;
import android.content.Context;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.domain.Tarea;

import java.util.ArrayList;
import java.util.List;

public class TareaDatabaseHelper  extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "agenda.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_TAREAS = "tareas";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE_TAREA = "nombreTarea";
    private static final String COLUMN_FECHA_HORA = "fechaHora";

    private static final String CREATE_TABLE_TAREAS =
            "CREATE TABLE IF NOT EXISTS " + TABLE_TAREAS + "(" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOMBRE_TAREA + " TEXT NOT NULL, " +
                    COLUMN_FECHA_HORA + " TEXT NOT NULL)";


    public TareaDatabaseHelper(Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);

    }



    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(CREATE_TABLE_TAREAS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAREAS);
        onCreate(db);

    }

    public long insertarTarea(Tarea tarea)
    {
        long idGenerado = 0;

        SQLiteDatabase db = this.getWritableDatabase();

        //String sql = "INSERT INTO " + TABLE_TAREAS + " VALUES(" + tarea.getNombreTarea()+ ", " + tarea.getFechaHora() +")";
        //db.execSQL(sql);

        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NOMBRE_TAREA, tarea.getNombreTarea() );
        contentValues.put(COLUMN_FECHA_HORA, tarea.getFechaHora() );

        idGenerado = db.insert(TABLE_TAREAS, null, contentValues);
        db.close();


        return idGenerado;
    }

    public List<Tarea> obtenerTodasLasTareas() {
        List<Tarea> listaTareas = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TAREAS + " ORDER BY " + COLUMN_ID + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Tarea tarea = new Tarea();
                tarea.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                tarea.setNombreTarea(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE_TAREA)));
                tarea.setFechaHora(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_HORA)));

                listaTareas.add(tarea);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listaTareas;
    }

    public int eliminarTarea(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_TAREAS, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();

        return rowsDeleted;
    }

    public int actualizarTarea(Tarea tarea) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOMBRE_TAREA, tarea.getNombreTarea());
        values.put(COLUMN_FECHA_HORA, tarea.getFechaHora());

        int rowsUpdated = db.update(TABLE_TAREAS, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(tarea.getId())});
        db.close();

        return rowsUpdated;
    }
}
