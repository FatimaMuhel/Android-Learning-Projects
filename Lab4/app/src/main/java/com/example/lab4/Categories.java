package com.example.lab4;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Categories extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_categories);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<String> loadCategories = getIntent().getStringArrayListExtra("LOAD_CATEGORIES");

        assert loadCategories != null;
        LinearLayout layout = findViewById(R.id.linear_categories);

        Button goBack = findViewById(R.id.goBackFromCategoriesToMain);


        try{
            int counter = 0;
            LinearLayout row = null;
            for (String categoryItem : loadCategories){
                if(counter % 2 == 0){
                    row = new LinearLayout(this);
                    row.setOrientation(LinearLayout.HORIZONTAL);
                    row.setLayoutParams(new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,0,1
                    ));
                    layout.addView(row);
                }
                Button cell = new Button(this);
                cell.setWidth(100);
                cell.setHeight(200);
                cell.setPadding(10,10,10,10);
                cell.setBackgroundColor(Color.parseColor("#4f34eb"));
                cell.setText(categoryItem);
                cell.setTextColor(Color.WHITE);
                cell.setTextSize(24);
                cell.setGravity(Gravity.CENTER);

                cell.setLayoutParams(new LinearLayout.LayoutParams(
                        0, ViewGroup.LayoutParams.MATCH_PARENT,1
                ));

                row.addView(cell);
                counter++;
            }
        }catch (Exception e){
            Toast.makeText(this,"Error: " + e,Toast.LENGTH_SHORT).show();
        }

        /*
        cell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Kolla id och "displaya" relevant data(produkter). Skapa en ny aktivitet för det
            }
        });
         */

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToMain = new Intent(Categories.this, MainActivity.class);
                startActivity(goToMain);
                finish();
            }
        });
    }
}