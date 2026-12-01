package com.example.tasky;
import android.content.*; import android.database.*; import android.database.sqlite.*; import java.util.*;
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME="tasky.db"; private static final int DB_VERSION=1;
    public DatabaseHelper(Context c){super(c,DB_NAME,null,DB_VERSION);}
    @Override public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE tasks (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, notes TEXT, date TEXT, time TEXT, priority TEXT, category TEXT, completed INTEGER DEFAULT 0)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){db.execSQL("DROP TABLE IF EXISTS tasks");onCreate(db);}

    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){db.execSQL("DROP TABLE IF EXISTS tasks");onCreate(db);}
    public long addTask(Task t){ContentValues v=values(t); return getWritableDatabase().insert("tasks",null,v);}
    public int updateTask(Task t){return getWritableDatabase().update("tasks",values(t),"id=?",new String[]{String.valueOf(t.id)});}
    public void deleteTask(int id){getWritableDatabase().delete("tasks","id=?",new String[]{String.valueOf(id)});}
    public void setCompleted(int id,boolean done){ContentValues v=new ContentValues();v.put("completed",done?1:0);getWritableDatabase().update("tasks",v,"id=?",new String[]{String.valueOf(id)});}
    private ContentValues values(Task t){ContentValues v=new ContentValues();v.put("title",t.title);v.put("notes",t.notes);v.put("date",t.date);v.put("time",t.time);v.put("priority",t.priority);v.put("category",t.category);v.put("completed",t.completed?1:0);return v;}
    public ArrayList<Task> getAllTasks(){ArrayList<Task> a=new ArrayList<>();Cursor c=getReadableDatabase().rawQuery("SELECT * FROM tasks ORDER BY date,time",null);try{while(c.moveToNext())a.add(new Task(c.getInt(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5),c.getString(6),c.getInt(7)==1));}finally{c.close();}return a;}}