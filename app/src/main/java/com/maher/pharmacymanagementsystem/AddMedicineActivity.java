package com.maher.pharmacymanagementsystem;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.maher.pharmacymanagementsystem.databinding.ActivityAddMedicineBinding;

import java.util.ArrayList;

public class AddMedicineActivity extends AppCompatActivity {
    private ActivityAddMedicineBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddMedicineBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSave.setOnClickListener(v -> {
            ArrayList<Medicine> list = MedicineManager.getMedicines(this);

            list.add(new Medicine(
                    binding.edtName.getText().toString(),
                    binding.edtCategory.getText().toString(),
                    Double.parseDouble(binding.edtPrice.getText().toString()),
                    Integer.parseInt(binding.edtQuantity.getText().toString())
            ));

            MedicineManager.saveMedicines(this, list);
            finish();
        });

    }
}