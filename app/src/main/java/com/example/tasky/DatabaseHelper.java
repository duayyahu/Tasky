package com.example.tasky;
import android.content.*; import android.database.*; import android.database.sqlite.*; import java.util.*;
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME="tasky.db"; private static final int DB_VERSION=1;
    public DatabaseHelper(Context c){super(c,DB_NAME,null,DB_VERSION);}
    @Override public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE tasks (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, notes TEXT, date TEXT, time TEXT, priority TEXT, category TEXT, completed INTEGER DEFAULT 0)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){db.execSQL("DROP TABLE IF EXISTS tasks");onCreate(db);}
}