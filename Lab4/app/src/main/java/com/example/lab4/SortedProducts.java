package com.example.lab4;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;
import java.util.function.Consumer;

public class SortedProducts extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sorted_products);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        FetchProducts data = new FetchProducts(this);
        String categoryItem = getIntent().getStringExtra("CATEGORY");
        int categoryID = getIntent().getIntExtra("ID",0);

        data.categoryParam = String.valueOf(categoryID);

        LinearLayout layout = findViewById(R.id.linear_sorted_products);
        TextView Title = findViewById(R.id.categoryTitle);
        Button goBack = findViewById(R.id.goBackFromSortedProducts);
        Button loadMore = findViewById(R.id.loadMoreFromSortedProducts);
        Title.setText(categoryItem);

        Consumer<List<Product>> render = products -> {
            LinearLayout row = null;
            if(products.isEmpty()){
                Toast.makeText(this,"All products loaded",Toast.LENGTH_SHORT).show();
            }

            for (int i = 0; i < products.size(); i++) {
                if (i % 2 == 0) {
                    row = new LinearLayout(this);
                    row.setOrientation(LinearLayout.HORIZONTAL);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    layout.addView(row, params);
                }

                Product product = products.get(i);

                LinearLayout cell = new LinearLayout(this);
                cell.setOrientation(LinearLayout.VERTICAL);
                cell.setGravity(Gravity.CENTER);
                cell.setBackgroundColor(Color.parseColor("#fd96ff"));

                ImageView image = new ImageView(this);
                image.setImageResource(R.drawable.food);
                image.setLayoutParams(new ViewGroup.LayoutParams(200, 200));

                TextView name = new TextView(this);
                name.setText(product.product);
                name.setTextColor(Color.WHITE);
                name.setTextSize(20);
                name.setGravity(Gravity.CENTER);

                cell.addView(image);
                cell.addView(name);
                cell.setOnClickListener(v -> {
                    Intent intent = new Intent(this, ItemInFocus.class);
                    intent.putExtra("CURRENT_PRODUCT", product);
                    startActivity(intent);
                });

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.MATCH_PARENT,1
                );
                params.setMargins(8,8,8,8);
                row.addView(cell, params);
            }
        };

        data.asyncTask(render);

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        loadMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    data.loadMore();
                    data.asyncTask(render);
                }catch (Exception e){
                    Toast.makeText(SortedProducts.this,
                            "Error: Could not load more products",
                            Toast.LENGTH_LONG).show();
                }

            }
        });
    }
}