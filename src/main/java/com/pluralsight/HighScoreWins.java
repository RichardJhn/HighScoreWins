package com.pluralsight;

public class HighScoreWins {
    public static void main(String[] args){

        String namesAndScore = "Slytherin:Gryffindor|23:59";

        String[] scoreCodeParts = namesAndScore.split("\\|");

        String names = scoreCodeParts[0];
        String score = scoreCodeParts[1];
        System.out.println(names);
        System.out.println(score);

        String[] namesArray = names.split("\\:");

        String name1 = namesArray[0];
        String name2 = namesArray[1];


        System.out.println(name1);
        System.out.println(name2);



    }
}
