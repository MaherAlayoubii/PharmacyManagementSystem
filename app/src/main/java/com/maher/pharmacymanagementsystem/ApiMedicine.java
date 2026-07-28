package com.maher.pharmacymanagementsystem;

public class ApiMedicine {
    private String name;
    private String manufacturer;
    private String purpose;

    public ApiMedicine(String name, String manufacturer, String purpose) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.purpose = purpose;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getPurpose() {
        return purpose;
    }
}