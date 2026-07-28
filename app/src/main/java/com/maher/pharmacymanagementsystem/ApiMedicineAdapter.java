package com.maher.pharmacymanagementsystem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ApiMedicineAdapter extends RecyclerView.Adapter<ApiMedicineAdapter.ViewHolder> {

    private final Context context;
    private final ArrayList<ApiMedicine> list;

    public ApiMedicineAdapter(Context context, ArrayList<ApiMedicine> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_api_medicine, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ApiMedicine m = list.get(position);
        holder.txtName.setText(m.getName());
        holder.txtManufacturer.setText(m.getManufacturer());
        holder.txtPurpose.setText(m.getPurpose());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtManufacturer, txtPurpose;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtApiName);
            txtManufacturer = itemView.findViewById(R.id.txtApiManufacturer);
            txtPurpose = itemView.findViewById(R.id.txtApiPurpose);
        }
    }
}