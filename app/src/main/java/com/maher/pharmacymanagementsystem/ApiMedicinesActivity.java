package com.maher.pharmacymanagementsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ApiMedicinesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private final ArrayList<ApiMedicine> medicineList = new ArrayList<>();

    private static final String API_URL =
            "https://api.fda.gov/drug/label.json?limit=20";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_medicines);

        recyclerView = findViewById(R.id.recyclerViewApi);
        progressBar = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ApiMedicineAdapter(this, medicineList));

        fetchMedicines();
    }

    private void fetchMedicines() {
        progressBar.setVisibility(View.VISIBLE);

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET, API_URL, null,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    parseResponse(response);
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Failed to load medicines. Check internet connection.", Toast.LENGTH_LONG).show();
                });

        queue.add(request);
    }

    private void parseResponse(JSONObject response) {
        try {
            JSONArray results = response.getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject item = results.getJSONObject(i);

                String name = "Unknown";
                String manufacturer = "Unknown manufacturer";
                String purpose = "No description available";

                if (item.has("openfda")) {
                    JSONObject openfda = item.getJSONObject("openfda");

                    if (openfda.has("brand_name")) {
                        name = openfda.getJSONArray("brand_name").getString(0);
                    }
                    if (openfda.has("manufacturer_name")) {
                        manufacturer = openfda.getJSONArray("manufacturer_name").getString(0);
                    }
                }

                if (item.has("purpose")) {
                    purpose = item.getJSONArray("purpose").getString(0);
                } else if (item.has("indications_and_usage")) {
                    purpose = item.getJSONArray("indications_and_usage").getString(0);
                }

                medicineList.add(new ApiMedicine(name, manufacturer, purpose));
            }

            recyclerView.getAdapter().notifyDataSetChanged();

        } catch (Exception e) {
            Toast.makeText(this, "Error parsing data", Toast.LENGTH_SHORT).show();
        }
    }
}