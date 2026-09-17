package com.example.lab2;

import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Random;

public class Hangman {

    /*
    * Fix keyboard position - Make Submit button visible on active:keyboard
    * Add graphics - ask about what exactly that means
    * */


    //----Context for Toast etc-----
    private final Game game;
    public Hangman(Game game){
        this.game = game;
    }

    //-------------Generate words for hangman-----------
    public ArrayList<String> wrongLetters = new ArrayList<String>();

    public String[] wordList = {
            "PIZZA",
            "HAMBURGER",
            "PASTA",
            "MEATBALLS",
            "SUSHI",
            "CHEESE",
            "MUSHROOM",
            "ONION",
            "CAKE",
            "BREAD"};

    Random random = new Random();
    public String rand = wordList[random.nextInt(wordList.length)];

    //--------- Check Game Status -------------
    public String CheckGameStatus(){
        for(int i = 0; i < rand.length(); i++) {
            TextView guess = game.findViewById(100 + i);
            if (guess.getText().toString().equals("?")) {
                return wrongLetters.size() == 7
                        ? "You get nothing, you lose!"
                        : null;
            }
        }
        return "Winner winner, Chicken Dinner!";
    }

    //----------- Place letter in the right spot------------
    public void PlaceLetter(String textValue){
        String letter = textValue.toUpperCase();
        boolean correct = false;
        ImageView img = game.findViewById(R.id.reaction);

        for(int i = 0; i < rand.length(); i++) {
            if (letter.equals(String.valueOf(rand.charAt(i)))) {
                TextView guess = game.findViewById(100 + i);
                img.setImageResource(R.drawable.thumbs_up);
                guess.setText(letter);
                correct = true;
            }
        }

        if(!correct && !wrongLetters.contains(letter) && wrongLetters.size() < 7){
            wrongLetters.add(letter);
            int index = wrongLetters.size() - 1;
            img.setImageResource(R.drawable.thumbs_down);
            TextView fail = game.findViewById(200 + index);
            fail.setText(letter);
        }
    }

    //--------------- Check input value-----------------
    public boolean CheckInput(String textValue, EditText inputValue){
        String input = textValue.toUpperCase();
        String message;
        if(input.length() > 1){
            message = "Submit one letter at a time";
            Toast.makeText(game, message,Toast.LENGTH_SHORT).show();
            inputValue.setText("");
            return false;
        }
        else if(input.isEmpty()){
            message = "You have to submit a letter";
            Toast.makeText(game,message,Toast.LENGTH_SHORT).show();
            inputValue.setText("");
            return false;
        }
        else if(!Character.isLetter(input.charAt(0))){
            message = "Only letters allowed";
            Toast.makeText(game,message, Toast.LENGTH_SHORT).show();
            inputValue.setText("");
            return false;
        }
        else {
            inputValue.setText("");
            return true;
        }
    }
}
