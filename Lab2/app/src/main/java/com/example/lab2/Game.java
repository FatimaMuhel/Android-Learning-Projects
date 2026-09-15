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
    GenerateSlots generateSlots = new GenerateSlots(this,hangman);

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
        generateSlots.GenerateGuessSlots(wordSlots);

        GridLayout wrongAnswer = findViewById(R.id.wrongAnswerSlots);
        wrongAnswer.setColumnCount(7);
        generateSlots.GenerateWrongSlots(wrongAnswer);

        Button submit = findViewById(R.id.submit);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText input = findViewById(R.id.input);
                String textValue = input.getText().toString();

                if(hangman.CheckInput(textValue, input)){
                    hangman.PlaceLetter(textValue);
                }
            }
        });
    }
}