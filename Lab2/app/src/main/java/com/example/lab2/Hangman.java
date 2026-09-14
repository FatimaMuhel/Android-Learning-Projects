package com.example.lab2;

import android.widget.TextView;

import java.util.Random;

public class Hangman {
    private final Game game;

    public Hangman(Game game){
        this.game = game;
    }
    //-------------Generate words for hangman-----------
    public String[] wordList = {
            "PIZZA",
            "HAMBURGER",
            "PASTA",
            "MEATBALLS",
            "SUSHI"};
    Random random = new Random();
    public String rand = wordList[random.nextInt(wordList.length)];

    //public String[] randArray = rand.split("");

    //----------- Place letter in the right spot------------
    public void PlaceLetter(String textValue){
        String letter = textValue.toUpperCase();
        for(int i = 0; i < rand.length(); i++){
            if (letter.equals(String.valueOf(rand.charAt(i))) ) {
                TextView guess = game.findViewById(i);
                guess.setText(letter);
            }
        }
    }


        /*
        * for(int i = 0; i < rand.length(); i++{
        *   if(String.valueOf(input.toUpperCase()) == String.valueOf(randArray[i]){
        *
        *   }
        * }
        *
        *
        *
        * */


    //--------------- Check input value-----------------
}
