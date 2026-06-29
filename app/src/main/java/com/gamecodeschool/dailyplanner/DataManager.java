package com.gamecodeschool.dailyplanner;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DataManager {

    private SQLiteDatabase db;

    public static final String TABLE_D_M_A_T_AND_N = "planner";

    public static final String TABLE_ROW_ID = "_id";
    public static final String TABLE_ROW_DATE = "date";
    public static final String TABLE_ROW_MUST_DO = "must_do";
    public static final String TABLE_ROW_APPOINTMENT = "appointment";
    public static final String TABLE_ROW_TODO = "todo";
    public static final String TABLE_ROW_NOTES = "notes";

    public DataManager(Context context){
        MyDatabaseHelper helper =
                new MyDatabaseHelper(context);
        db = helper.getWritableDatabase();
    }

    public void insert(
            String date,
            String must_do,
            String appointment,
            String todo,
            String notes){

        db.execSQL(
                "INSERT INTO " +
                        TABLE_D_M_A_T_AND_N +
                        "(date,must_do,appointment,todo,notes) " +
                        "VALUES(?,?,?,?,?)",
                new Object[]{
                        date,
                        must_do,
                        appointment,
                        todo,
                        notes
                });
    }

    public void delete(String date){

        db.execSQL(
                "DELETE FROM " +
                        TABLE_D_M_A_T_AND_N +
                        " WHERE date=?",
                new Object[]{date});
    }

    public Cursor selectAll(){
        return db.rawQuery(
                "SELECT * FROM " +
                        TABLE_D_M_A_T_AND_N,
                null);
    }

    private static class MyDatabaseHelper
            extends SQLiteOpenHelper {

        private static final String DB_NAME =
                "planner.db";

        private static final int DB_VERSION = 1;

        MyDatabaseHelper(Context context){
            super(
                    context,
                    DB_NAME,
                    null,
                    DB_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db){

            db.execSQL(
                    "CREATE TABLE planner(" +
                            "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "date TEXT," +
                            "must_do TEXT," +
                            "appointment TEXT," +
                            "todo TEXT," +
                            "notes TEXT)");
        }

        @Override
        public void onUpgrade(
                SQLiteDatabase db,
                int oldVersion,
                int newVersion){

            db.execSQL(
                    "DROP TABLE IF EXISTS planner");

            onCreate(db);
        }
    }
}