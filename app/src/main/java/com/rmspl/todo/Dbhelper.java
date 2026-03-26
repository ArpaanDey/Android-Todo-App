package com.rmspl.todo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class Dbhelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "Todo.db";
    private static final int DB_VERSION = 3;
    private static final String TABLE_NAME = "user_task";
    private static final String COL_ID="id";
    private static final String COL_TASK_TITLE="title";
    private static final String START_TIME="start_time";
    private static final String END_TIME="end_time";

    public Dbhelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE "  + TABLE_NAME + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TASK_TITLE + " TEXT, "+ START_TIME + " INTEGER, "+ END_TIME + " INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertdata(String task,int start,int end) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues adddata = new ContentValues();
            adddata.put(COL_TASK_TITLE, task);
            adddata.put(START_TIME,start);
            adddata.put(END_TIME,end);
            long result = db.insert(TABLE_NAME, null, adddata);
            db.close();
            return result != -1;
        } catch (Exception e) {
            Log.d("errordbtask", e.toString());
            return false;
        }
    }

    public boolean updatedata(int id, String task, int start, int end) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_TASK_TITLE, task);
            contentValues.put(START_TIME, start);
            contentValues.put(END_TIME, end);
            int result = db.update(TABLE_NAME, contentValues, COL_ID + " = ?", new String[]{String.valueOf(id)});
            db.close();
            return result > 0;
        } catch (Exception e) {
            Log.d("errordbtaskupdate", e.toString());
            return false;
        }
    }

    public ArrayList<Todo> getdata()
    {
        try {
            ArrayList<Todo> list = new ArrayList<>();
            SQLiteDatabase db = this.getReadableDatabase();
            Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
            while (cursor.moveToNext()) {
                list.add(new Todo(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2),
                        cursor.getInt(3)));
            }
            cursor.close();
            return list;
        }catch (Exception e){
            Log.d("errortogetdb", e.toString());
            e.printStackTrace();
        }

        return null;
    }

    public boolean deletedata(int id)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        int result= db.delete(TABLE_NAME,COL_ID+" = ?",new String[]{String.valueOf(id)});
        db.close();
        return result != -1;

    }
}
