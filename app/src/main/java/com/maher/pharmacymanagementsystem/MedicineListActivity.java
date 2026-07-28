package com.maher.pharmacymanagementsystem;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.maher.pharmacymanagementsystem.databinding.ActivityMedicineListBinding;

import java.util.ArrayList;

public class MedicineListActivity extends AppCompatActivity {
    private ActivityMedicineListBinding binding;
    private MedicineAdapter adapter;
    private ArrayList<Medicine> medicineList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMedicineListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        medicineList = MedicineManager.getMedicines(this);
        adapter = new MedicineAdapter(this, medicineList);
        binding.recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        medicineList.clear();
        medicineList.addAll(MedicineManager.getMedicines(this));
        adapter.notifyDataSetChanged();
    }
}