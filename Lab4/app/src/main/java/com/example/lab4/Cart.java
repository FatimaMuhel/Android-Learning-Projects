package com.example.lab4;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Cart extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        CartLogic cart = new CartLogic(this);

        Button goBack = findViewById(R.id.goBackFromCart);
        Button checkout = findViewById(R.id.goToCheckoutFromCart);

        updateCartView();

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        checkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double total = cart.getTotal();
                try{
                    cart.removeAll();
                    updateCartView();
                    Toast.makeText(Cart.this,
                            "Your total is: $ " + total,
                            Toast.LENGTH_LONG).show();
                }catch (IllegalStateException e){
                    Toast.makeText(Cart.this,
                            "Couldn't update your cart",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void updateCartView(){
        CartLogic cart = new CartLogic(this);
        LinearLayout linear = findViewById(R.id.linear_cart);
        linear.removeAllViews();
        TextView total = new TextView(this);
        total.setTextSize(20);
        total.setText(String.format(Locale.getDefault(),"Total: $ %.2f",cart.getTotal()));
        linear.addView(total);

        for(Product item: cart.getItems()){
            TextView prodItem = new TextView(this);
            prodItem.setTextSize(20);
            prodItem.setText(item.product + " $" + item.price);

            Button remove = new Button(this);
            remove.setTextSize(20);
            remove.setText("Remove");
            remove.setBackgroundColor(Color.parseColor("#fd96ff"));
            remove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cart.removeFromCart(item);
                    updateCartView();
                }
            });
            linear.addView(prodItem);
            linear.addView(remove);
        }
    }
}