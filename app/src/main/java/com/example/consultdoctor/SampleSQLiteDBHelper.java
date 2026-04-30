package com.example.consultdoctor;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class SampleSQLiteDBHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 2;
    public static final String DATABASE_NAME = "diagnosis_log";
    public static final String TABLE_NAME = "diagnosis_history";
    public static final String ID = "id";
    public static final String CREATED_AT = "created_at";
    public static final String RESULT = "result";

    public static final String LOG = "log";

    public SampleSQLiteDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                LOG + " TEXT, " +
                RESULT + " TEXT, " +
                CREATED_AT + " TEXT" + ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(sqLiteDatabase);
    }


    public void addDiagnosisLog(DiagnosisResult diagnosisResult){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(LOG,diagnosisResult.getLog());
        values.put(RESULT,diagnosisResult.getResult());
        values.put(CREATED_AT,diagnosisResult.getCreated_at());

        db.insert(TABLE_NAME,null,values);
        db.close();
    }

//    public List<DiagnosisResult> getAllDiagnosisLog(){
//        List<DiagnosisResult> diagnosisResultList = new ArrayList<>();
//        String selectQuery = "SELECT * FROM "+ TABLE_NAME;
//        SQLiteDatabase db = this.getWritableDatabase();
//
//        Cursor cursor = db.rawQuery(selectQuery,null);
//
//        if(cursor.moveToFirst()){
//            do{
//                DiagnosisResult diagnosisResult = new DiagnosisResult();
//                diagnosisResult.setLog(cursor.getString(1));
//                diagnosisResult.setResult(cursor.getString(2));
//                diagnosisResult.setCreated_at(cursor.getString(3));
//                diagnosisResultList.add(diagnosisResult);
//
//
//            }while (cursor.moveToNext());
//        }
//
//        return diagnosisResultList;
//    }

    public List<DiagnosisResult> getAllDiagnosisLog() {
        List<DiagnosisResult> diagnosisResultList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                DiagnosisResult diagnosisResult = new DiagnosisResult();
                diagnosisResult.setLog(cursor.getString(1));
                diagnosisResult.setResult(cursor.getString(2));
                diagnosisResult.setCreated_at(cursor.getString(3));
                diagnosisResultList.add(diagnosisResult);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return diagnosisResultList;
    }


    public int getDiagnosisResultCount(){
        String countQuery = "SELECT * FROM "+ TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery,null);
        cursor.close();
        return  cursor.getCount();
    }


}
