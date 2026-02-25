package com.maher.pharmacymanagementsystem;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class UserManager {

    private static final String PREF_NAME = "users_pref";
    private static final String USERS_KEY = "users_list";

    public static ArrayList<User> getUsers(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(USERS_KEY, null);

        if (json == null) return new ArrayList<>();

        Type type = new TypeToken<ArrayList<User>>() {
        }.getType();
        return new Gson().fromJson(json, type);
    }

    public static void saveUsers(Context context, ArrayList<User> users) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(USERS_KEY, new Gson().toJson(users)).apply();
    }

    public static boolean register(Context context, String username, String password) {
        ArrayList<User> users = getUsers(context);

        for (User u : users)
            if (u.username.equals(username))
                return false;

        users.add(new User(username, password));
        saveUsers(context, users);
        return true;
    }

    public static boolean login(Context context, String username, String password) {
        ArrayList<User> users = getUsers(context);

        for (User u : users)
            if (u.username.equals(username) && u.password.equals(password)) {
                prefs(context).edit().putString("currentUser", username).apply();
                return true;
            }
        return false;
    }

    public static String getCurrentUser(Context context) {
        return prefs(context).getString("currentUser", null);
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
}

