package com.maher.pharmacymanagementsystem;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.maher.pharmacymanagementsystem.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        binding.btnAddMedicine.setOnClickListener(v ->
                startActivity(new Intent(this, AddMedicineActivity.class)));


        binding.btnViewMedicines.setOnClickListener(v ->
                startActivity(new Intent(this, MedicineListActivity.class)));

        binding.btnBrowseApi.setOnClickListener(v ->
                startActivity(new Intent(this, ApiMedicinesActivity.class)));

        binding.btnAbout.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));

        binding.btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}