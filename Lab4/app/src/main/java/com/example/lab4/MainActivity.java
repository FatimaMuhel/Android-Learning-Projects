package com.example.lab4;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        FetchCategories data = new FetchCategories(this);
        Button cart = findViewById(R.id.goToCartFromMain);
        Button unsorted = findViewById(R.id.gotoUnsortedFromMain);
        LinearLayout layout = findViewById(R.id.linear_categories);

        try{
            data.asyncTask(CategoryList -> {
                layout.removeAllViews();
                for(Category category : CategoryList){
                    Button categoryBtn = new Button(this);
                    categoryBtn.setText(category.category);
                    categoryBtn.setTextSize(20);

                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            0,
                            1
                    );
                    params.setMargins(8,8,8,8);
                    categoryBtn.setLayoutParams(params);
                    categoryBtn.setBackgroundColor(Color.parseColor("#fd96ff"));
                    categoryBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent goToSorted = new Intent(MainActivity.this, SortedProducts.class);
                            goToSorted.putExtra("CATEGORY", category.category);
                            goToSorted.putExtra("ID", category.id);
                            startActivity(goToSorted);
                        }
                    });
                    layout.addView(categoryBtn);
                }
            });

        }catch (Exception e){
            Toast.makeText(this,"Error: Could not load categories",Toast.LENGTH_SHORT).show();
        }

        cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToCart = new Intent(MainActivity.this, Cart.class);
                startActivity(goToCart);
            }
        });

        unsorted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToUnsorted = new Intent(MainActivity.this, UnsortedProducts.class);
                startActivity(goToUnsorted);
            }
        });

    }
}