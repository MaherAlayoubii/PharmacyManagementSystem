package com.maher.pharmacymanagementsystem;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "pharmacy.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_MEDICINES = "medicines";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_CATEGORY = "category";
    public static final String COL_PRICE = "price";
    public static final String COL_QUANTITY = "quantity";
    public static final String COL_OWNER = "owner";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_MEDICINES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_CATEGORY + " TEXT, " +
                COL_PRICE + " REAL, " +
                COL_QUANTITY + " INTEGER, " +
                COL_OWNER + " TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDICINES);
        onCreate(db);
    }

    public long insertMedicine(String owner, Medicine m) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, m.getName());
        cv.put(COL_CATEGORY, m.getCategory());
        cv.put(COL_PRICE, m.getPrice());
        cv.put(COL_QUANTITY, m.getQuantity());
        cv.put(COL_OWNER, owner);
        long id = db.insert(TABLE_MEDICINES, null, cv);
        db.close();
        return id;
    }

    public ArrayList<Medicine> getMedicines(String owner) {
        ArrayList<Medicine> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_MEDICINES, null, COL_OWNER + "=?",
                new String[]{owner}, null, null, COL_ID + " DESC");

        while (c.moveToNext()) {
            Medicine m = new Medicine(
                    c.getString(c.getColumnIndexOrThrow(COL_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_CATEGORY)),
                    c.getDouble(c.getColumnIndexOrThrow(COL_PRICE)),
                    c.getInt(c.getColumnIndexOrThrow(COL_QUANTITY))
            );
            m.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
            list.add(m);
        }
        c.close();
        db.close();
        return list;
    }

    public void updateMedicine(Medicine m) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, m.getName());
        cv.put(COL_CATEGORY, m.getCategory());
        cv.put(COL_PRICE, m.getPrice());
        cv.put(COL_QUANTITY, m.getQuantity());
        db.update(TABLE_MEDICINES, cv, COL_ID + "=?", new String[]{String.valueOf(m.getId())});
        db.close();
    }

    public void deleteMedicine(long id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_MEDICINES, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public Medicine getMedicineById(long id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_MEDICINES, null, COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        Medicine m = null;
        if (c.moveToFirst()) {
            m = new Medicine(
                    c.getString(c.getColumnIndexOrThrow(COL_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_CATEGORY)),
                    c.getDouble(c.getColumnIndexOrThrow(COL_PRICE)),
                    c.getInt(c.getColumnIndexOrThrow(COL_QUANTITY))
            );
            m.setId(c.getLong(c.getColumnIndexOrThrow(COL_ID)));
        }
        c.close();
        db.close();
        return m;
    }
}