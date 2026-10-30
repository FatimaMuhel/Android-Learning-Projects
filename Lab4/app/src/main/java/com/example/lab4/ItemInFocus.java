package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ItemInFocus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_item_in_focus);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Product current = (Product) getIntent().getSerializableExtra("CURRENT_PRODUCT");
        CartLogic logic = new CartLogic(this);

        Button goBack = findViewById(R.id.goBackFromFocus);
        Button cart = findViewById(R.id.cartFromFocus);
        Button buy = findViewById(R.id.buy);
        TextView Title = findViewById(R.id.itemInFocusTitle);
        TextView Price = findViewById(R.id.priceTag);
        TextView Category = findViewById(R.id.category);
        TextView Company = findViewById(R.id.company);
        TextView Description = findViewById(R.id.description);

        Title.setText(current.product);
        Price.setText("$" + String.valueOf(current.price));
        Category.setText("Category: " + current.category);
        Company.setText("Company: " + current.company);
        Description.setText("Description: " + current.description);

        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    logic.addToCart(current);
                    Toast.makeText(ItemInFocus.this,
                            "Added to cart",
                            Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Toast.makeText(ItemInFocus.this,
                            "Could not add to cart",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        goBack.setOnClickListener(v -> finish());

        cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToCart = new Intent(ItemInFocus.this, Cart.class);
                startActivity(goToCart);
            }
        });
    }
}