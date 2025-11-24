package com.example.cofeecatalog.network;

import com.example.cofeecatalog.model.Drink;
import com.example.cofeecatalog.model.DrinksResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    // Получить список всех напитков
    @GET("drinks")
    Call<DrinksResponse> getDrinks();

    // Получить напиток по ID
    @GET("drinks/{id}")
    Call<Drink> getDrink(@Path("id") int id);

    // Создать новый напиток
    @POST("drinks")
    Call<Drink> createDrink(@Body Drink drink);
}