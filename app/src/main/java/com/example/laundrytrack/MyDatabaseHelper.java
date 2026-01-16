package com.example.laundrytrack;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class MyDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "LaundryDB";
    private static final String TABLE_NAME = "orders";

    public MyDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, berat REAL, harga INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old, int n) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // [C]REATE
    public void tambahData(String nama, double berat, int harga) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("berat", berat);
        cv.put("harga", harga);
        db.insert(TABLE_NAME, null, cv);
    }

    // [R]EAD
    public List<LaundryOrder> ambilSemuaData() {
        List<LaundryOrder> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY id DESC", null);
        while (res.moveToNext()) {
            list.add(new LaundryOrder(res.getInt(0), res.getString(1), res.getDouble(2), res.getInt(3)));
        }
        res.close();
        return list;
    }

    // [U]PDATE
    public void updateData(int id, String nama, double berat, int harga) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("berat", berat);
        cv.put("harga", harga);
        db.update(TABLE_NAME, cv, "id = ?", new String[]{String.valueOf(id)});
    }

    // [D]ELETE
    public void hapusData(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id = ?", new String[]{String.valueOf(id)});
    }
}