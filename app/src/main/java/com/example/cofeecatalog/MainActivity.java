package com.example.cofeecatalog;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cofeecatalog.model.Drink;
import com.example.cofeecatalog.model.DrinksResponse;
import com.example.cofeecatalog.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    private TextView tvResult;
    private Button btnGetDrinks;
    private Button btnGetDrinkById;
    private Button btnCreateDrink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);
        btnGetDrinks = findViewById(R.id.btnGetDrinks);
        btnGetDrinkById = findViewById(R.id.btnGetDrinkById);
        btnCreateDrink = findViewById(R.id.btnCreateDrink);

        btnGetDrinks.setOnClickListener(v -> getAllDrinks());
        btnGetDrinkById.setOnClickListener(v -> getDrinkById(1));
        btnCreateDrink.setOnClickListener(v -> createNewDrink());
    }

    private void getAllDrinks() {
        Log.d(TAG, "=== Запрос GET /drinks ===");
        tvResult.setText("Загрузка...");

        Call<DrinksResponse> call = RetrofitClient.getInstance()
                .getApiService()
                .getDrinks();

        call.enqueue(new Callback<DrinksResponse>() {
            @Override
            public void onResponse(Call<DrinksResponse> call, Response<DrinksResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    DrinksResponse drinksResponse = response.body();

                    StringBuilder result = new StringBuilder("📋 СПИСОК НАПИТКОВ\n\n");
                    for (Drink drink : drinksResponse.getDrinks()) {
                        result.append("ID: ").append(drink.getId()).append("\n");
                        result.append("☕ ").append(drink.getName()).append("\n");
                        result.append("📝 ").append(drink.getDescription()).append("\n");
                        result.append("💪 ").append(drink.getStrength()).append("\n");
                        result.append("─────────────\n\n");

                        Log.d(TAG, drink.toString());
                    }

                    tvResult.setText(result.toString());
                    Toast.makeText(MainActivity.this,
                            "✅ Загружено " + drinksResponse.getDrinks().size() + " напитков",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Log.e(TAG, "Ошибка: " + response.code());
                    tvResult.setText("❌ Ошибка: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<DrinksResponse> call, Throwable t) {
                Log.e(TAG, "Ошибка сети: " + t.getMessage());
                tvResult.setText("❌ Ошибка сети:\n" + t.getMessage());
                Toast.makeText(MainActivity.this, "Ошибка подключения", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getDrinkById(int id) {
        Log.d(TAG, "=== Запрос GET /drinks/" + id + " ===");
        tvResult.setText("Загрузка напитка...");

        Call<Drink> call = RetrofitClient.getInstance()
                .getApiService()
                .getDrink(id);

        call.enqueue(new Callback<Drink>() {
            @Override
            public void onResponse(Call<Drink> call, Response<Drink> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Drink drink = response.body();

                    String result = "🔍 НАПИТОК ПО ID\n\n" +
                            "ID: " + drink.getId() + "\n" +
                            "☕ " + drink.getName() + "\n" +
                            "📝 " + drink.getDescription() + "\n" +
                            "💪 " + drink.getStrength();

                    tvResult.setText(result);
                    Log.d(TAG, drink.toString());
                    Toast.makeText(MainActivity.this, "✅ Найден: " + drink.getName(), Toast.LENGTH_SHORT).show();
                } else {
                    Log.w(TAG, "Напиток не найден (404)");
                    tvResult.setText("❌ Напиток не найден");
                }
            }

            @Override
            public void onFailure(Call<Drink> call, Throwable t) {
                Log.e(TAG, "Ошибка: " + t.getMessage());
                tvResult.setText("❌ Ошибка: " + t.getMessage());
            }
        });
    }

    private void createNewDrink() {
        Log.d(TAG, "=== Запрос POST /drinks ===");
        tvResult.setText("Создание напитка...");

        Drink newDrink = new Drink("Кортадо", "Эспрессо с молоком", "высокая");

        Call<Drink> call = RetrofitClient.getInstance()
                .getApiService()
                .createDrink(newDrink);

        call.enqueue(new Callback<Drink>() {
            @Override
            public void onResponse(Call<Drink> call, Response<Drink> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Drink createdDrink = response.body();

                    String result = "✨ НАПИТОК СОЗДАН\n\n" +
                            "ID: " + createdDrink.getId() + "\n" +
                            "☕ " + createdDrink.getName() + "\n" +
                            "📝 " + createdDrink.getDescription() + "\n" +
                            "💪 " + createdDrink.getStrength();

                    tvResult.setText(result);
                    Log.d(TAG, "Создан: " + createdDrink.toString());
                    Toast.makeText(MainActivity.this, "✅ Создано!", Toast.LENGTH_SHORT).show();
                } else {
                    tvResult.setText("❌ Ошибка создания");
                }
            }

            @Override
            public void onFailure(Call<Drink> call, Throwable t) {
                Log.e(TAG, "Ошибка: " + t.getMessage());
                tvResult.setText("❌ Ошибка: " + t.getMessage());
            }
        });
    }
}