package com.maher.pharmacymanagementsystem;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private Context context;
    private ArrayList<Medicine> medicineList;

    public MedicineAdapter(Context context, ArrayList<Medicine> medicineList) {
        this.context = context;
        this.medicineList = medicineList;
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        Medicine m = medicineList.get(position);

        holder.txtName.setText(m.getName());
        holder.txtPrice.setText("Price: $" + m.getPrice());

        holder.btnDetails.setOnClickListener(v -> {
            if (medicineList.size() == 0) {
                Toast.makeText(context, "No medicines available", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(context, MedicineDetailsActivity.class);
            intent.putExtra("position", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return medicineList.size();
    }

    static class MedicineViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtPrice;
        Button btnDetails;

        public MedicineViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            btnDetails = itemView.findViewById(R.id.btnDetails);
        }
    }
}
