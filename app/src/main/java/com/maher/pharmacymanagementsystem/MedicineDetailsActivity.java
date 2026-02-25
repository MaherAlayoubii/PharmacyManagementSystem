package com.maher.pharmacymanagementsystem;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.maher.pharmacymanagementsystem.databinding.ActivityMedicineDetailsBinding;

import java.util.ArrayList;

public class MedicineDetailsActivity extends AppCompatActivity {

    private ActivityMedicineDetailsBinding binding;
    private ArrayList<Medicine> medicineList;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMedicineDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        medicineList = MedicineManager.getMedicines(this);

        if (medicineList.size() == 0) {
            Toast.makeText(this, "No medicines available", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        position = getIntent().getIntExtra("position", -1);
        if (position == -1 || position >= medicineList.size()) {
            Toast.makeText(this, "Invalid medicine selected", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadMedicineData();
        setupButtons();
    }

    private void loadMedicineData() {
        Medicine m = medicineList.get(position);

        binding.edtName.setText(m.getName());
        binding.edtCategory.setText(m.getCategory());
        binding.edtPrice.setText(String.valueOf(m.getPrice()));
        binding.edtQuantity.setText(String.valueOf(m.getQuantity()));
    }

    private void setupButtons() {

        binding.btnUpdate.setOnClickListener(v -> {
            Medicine m = medicineList.get(position);

            m.setName(binding.edtName.getText().toString());
            m.setCategory(binding.edtCategory.getText().toString());
            m.setPrice(Double.parseDouble(binding.edtPrice.getText().toString()));
            m.setQuantity(Integer.parseInt(binding.edtQuantity.getText().toString()));

            MedicineManager.saveMedicines(this, medicineList);
            Toast.makeText(this, "Medicine updated successfully", Toast.LENGTH_SHORT).show();
        });

        binding.btnDelete.setOnClickListener(v -> {
            medicineList.remove(position);
            MedicineManager.saveMedicines(this, medicineList);
            Toast.makeText(this, "Medicine deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
