package com.maher.pharmacymanagementsystem;

import java.util.ArrayList;

public class MedicineRepository {
    public static ArrayList<Medicine> medicineList = new ArrayList<>();

    public static ArrayList<Medicine> getMedicineList() {
        return medicineList;
    }

    public static void setMedicineList(ArrayList<Medicine> medicineList) {
        MedicineRepository.medicineList = medicineList;
    }
}