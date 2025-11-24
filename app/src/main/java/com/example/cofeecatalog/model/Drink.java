package com.example.cofeecatalog.model;

import com.google.gson.annotations.SerializedName;

public class Drink {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private String description;

    @SerializedName("strength")
    private String strength;

    // Конструктор для создания нового напитка (без id)
    public Drink(String name, String description, String strength) {
        this.name = name;
        this.description = description;
        this.strength = strength;
    }

    // Полный конструктор
    public Drink(int id, String name, String description, String strength) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.strength = strength;
    }

    // Геттеры и сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStrength() {
        return strength;
    }

    public void setStrength(String strength) {
        this.strength = strength;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", strength='" + strength + '\'' +
                '}';
    }
}