package com.maher.pharmacymanagementsystem;

import android.content.Context;

import java.util.ArrayList;

public class MedicineManager {

    public static ArrayList<Medicine> getMedicines(Context context) {
        String user = UserManager.getCurrentUser(context);
        if (user == null) return new ArrayList<>();
        return new DBHelper(context).getMedicines(user);
    }

    public static void addMedicine(Context context, Medicine m) {
        String user = UserManager.getCurrentUser(context);
        if (user == null) return;
        new DBHelper(context).insertMedicine(user, m);
    }

    public static void updateMedicine(Context context, Medicine m) {
        new DBHelper(context).updateMedicine(m);
    }

    public static void deleteMedicine(Context context, long id) {
        new DBHelper(context).deleteMedicine(id);
    }

    public static Medicine getMedicineById(Context context, long id) {
        return new DBHelper(context).getMedicineById(id);
    }
}