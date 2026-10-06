package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        FetchData data = new FetchData(this);

        Button cart = findViewById(R.id.goToCartFromMain);
        Button categories = findViewById(R.id.goToCategoriesFromMain);
        //GridLayout grid = findViewById(R.id.mainGrid);

        cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToCart = new Intent(MainActivity.this, Cart.class);
                startActivity(goToCart);
            }
        });

        categories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                data.asyncTask(CategoryList -> {
                    Intent goToCategories = new Intent(MainActivity.this, Categories.class);

                    goToCategories.putStringArrayListExtra(
                            "LOAD_CATEGORIES",
                            new ArrayList<>(CategoryList));

                    startActivity(goToCategories);
                });
            }
        });
    }
}