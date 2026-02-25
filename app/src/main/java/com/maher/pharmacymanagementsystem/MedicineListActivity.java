package com.maher.pharmacymanagementsystem;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.maher.pharmacymanagementsystem.databinding.ActivityMedicineListBinding;

public class MedicineListActivity extends AppCompatActivity {
    private ActivityMedicineListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMedicineListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ArrayList<Medicine> list = MedicineManager.getMedicines(this);
        binding.recyclerView.setAdapter(new MedicineAdapter( this,list));
    }

}