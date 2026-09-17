package com.example.lab2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;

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

            //For: Hide keyboard after submit to make potential failed guesses visible
            //---------------------------------------------------------------
                // Source - https://stackoverflow.com/q/13593069
                // Posted by Martin Shinks, modified by community. See post 'Timeline' for change history
                // Retrieved 2026-09-17, License - CC BY-SA 4.0

                LinearLayout layout = findViewById(R.id.linear);
                InputMethodManager imm = (InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(layout.getWindowToken(), 0);
            //---------------------------------------------------------------

                EditText input = findViewById(R.id.input);
                String textValue = input.getText().toString();

                if(hangman.CheckInput(textValue, input)) {
                    hangman.PlaceLetter(textValue);

                    String resultMessage = hangman.CheckGameStatus();
                    if(resultMessage != null){
                        Intent Results = new Intent(Game.this,PostGame.class);
                        Results.putExtra("result_message", resultMessage);
                        startActivity(Results);
                        finish();
                    }
                }
            }
        });
    }
}