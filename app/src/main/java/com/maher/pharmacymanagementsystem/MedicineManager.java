package com.maher.pharmacymanagementsystem;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class MedicineManager {

    public static ArrayList<Medicine> getMedicines(Context context) {
        String user = UserManager.getCurrentUser(context);
        if (user == null) return new ArrayList<>();

        SharedPreferences prefs = context.getSharedPreferences("medicines", Context.MODE_PRIVATE);
        String json = prefs.getString("medicines_" + user, null);

        if (json == null) return new ArrayList<>();

        Type type = new TypeToken<ArrayList<Medicine>>() {
        }.getType();
        return new Gson().fromJson(json, type);
    }

    public static void saveMedicines(Context context, ArrayList<Medicine> list) {
        String user = UserManager.getCurrentUser(context);
        if (user == null) return;

        SharedPreferences prefs = context.getSharedPreferences("medicines", Context.MODE_PRIVATE);
        prefs.edit()
                .putString("medicines_" + user, new Gson().toJson(list))
                .apply();
    }
}
