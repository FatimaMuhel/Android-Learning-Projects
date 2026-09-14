package com.example.lab2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Game extends AppCompatActivity {
    Hangman hangman = new Hangman(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        GridLayout wordSlots = findViewById(R.id.wordSlots);
        wordSlots.setColumnCount(hangman.rand.length());

        for(int i = 0; i < hangman.rand.length(); i++){
            TextView guess = new TextView(this);
            guess.setId(i);
            guess.setText("-");
            guess.setTextSize(34);
            guess.setGravity(Gravity.CENTER);

            // Source - https://stackoverflow.com/a/44821607
            // Posted by Kaushal28
            // Retrieved 2026-09-14, License - CC BY-SA 3.0
            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED, 1f),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f));


            wordSlots.addView(guess, params);
        }

        Button submit = findViewById(R.id.submit);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText input = findViewById(R.id.input);
                String textValue = input.getText().toString();
                hangman.PlaceLetter(textValue);
            }
        });
    }
}