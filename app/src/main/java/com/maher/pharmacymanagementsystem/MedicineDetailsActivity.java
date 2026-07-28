package com.maher.pharmacymanagementsystem;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.maher.pharmacymanagementsystem.databinding.ActivityMedicineDetailsBinding;

public class MedicineDetailsActivity extends AppCompatActivity {

    private ActivityMedicineDetailsBinding binding;
    private Medicine medicine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMedicineDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        long id = getIntent().getLongExtra("medicineId", -1);
        if (id == -1) {
            Toast.makeText(this, "Invalid medicine selected", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        medicine = MedicineManager.getMedicineById(this, id);
        if (medicine == null) {
            Toast.makeText(this, "Medicine not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadMedicineData();
        setupButtons();
    }

    private void loadMedicineData() {
        binding.edtName.setText(medicine.getName());
        binding.edtCategory.setText(medicine.getCategory());
        binding.edtPrice.setText(String.valueOf(medicine.getPrice()));
        binding.edtQuantity.setText(String.valueOf(medicine.getQuantity()));
    }

    private void setupButtons() {
        binding.btnUpdate.setOnClickListener(v -> {
            medicine.setName(binding.edtName.getText().toString());
            medicine.setCategory(binding.edtCategory.getText().toString());
            medicine.setPrice(Double.parseDouble(binding.edtPrice.getText().toString()));
            medicine.setQuantity(Integer.parseInt(binding.edtQuantity.getText().toString()));

            MedicineManager.updateMedicine(this, medicine);
            Toast.makeText(this, "Medicine updated successfully", Toast.LENGTH_SHORT).show();
        });

        binding.btnDelete.setOnClickListener(v -> {
            MedicineManager.deleteMedicine(this, medicine.getId());
            Toast.makeText(this, "Medicine deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}