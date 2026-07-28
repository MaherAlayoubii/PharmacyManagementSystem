package com.maher.pharmacymanagementsystem;

import android.content.Context;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class UserManager {

    public interface AuthCallback {
        void onResult(boolean success, String errorMessage);
    }

    public static void register(String email, String password, AuthCallback callback) {
        FirebaseAuth.getInstance()
                .createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onResult(true, null);
                    } else {
                        callback.onResult(false, task.getException() != null
                                ? task.getException().getMessage() : "Registration failed");
                    }
                });
    }

    public static void login(String email, String password, AuthCallback callback) {
        FirebaseAuth.getInstance()
                .signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onResult(true, null);
                    } else {
                        callback.onResult(false, task.getException() != null
                                ? task.getException().getMessage() : "Login failed");
                    }
                });
    }

    public static void logout() {
        FirebaseAuth.getInstance().signOut();
    }

    public static String getCurrentUser(Context context) {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return user != null ? user.getUid() : null;
    }
}