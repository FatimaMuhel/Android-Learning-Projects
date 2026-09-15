package com.example.lab2;

import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.TextView;

public class GenerateSlots {
    private final Game game;
    private final Hangman hangman;

    public GenerateSlots(Game game, Hangman hangman){
        this.game = game;
        this.hangman = hangman;
    }

    public void GenerateGuessSlots(GridLayout wordSlots){
        for(int i = 0; i < hangman.rand.length(); i++){
            TextView guess = new TextView(game);
            guess.setId(100 + i);
            guess.setText("?");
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
    }

    public void GenerateWrongSlots(GridLayout wrongAnswer){
        for(int i = 0; i < 7; i++){
            TextView fail = new TextView(game);
            fail.setId(200 + i);
            fail.setText("-");
            fail.setTextSize(34);
            fail.setGravity(Gravity.CENTER);

            // Source - https://stackoverflow.com/a/44821607
            // Posted by Kaushal28
            // Retrieved 2026-09-14, License - CC BY-SA 3.0
            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED, 1f),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f));

            wrongAnswer.addView(fail, params);
        }
    }
}
