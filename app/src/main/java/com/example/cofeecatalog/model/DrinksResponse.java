package com.example.cofeecatalog.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DrinksResponse {
    @SerializedName("drinks")
    private List<Drink> drinks;

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }
}