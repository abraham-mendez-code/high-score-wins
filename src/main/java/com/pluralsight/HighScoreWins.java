package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {

    public static Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) {

        // this is the loop control variable
        boolean valid = false;

        while (!valid) {

            // this uses System.out.print to ask for a game score
            System.out.print("Please enter a game score: ");
            String gameScoreRaw = userInput.nextLine();

            // this uses .split to split the input into parts
            String[] gameScores = gameScoreRaw.split("[:|]");

            // if the input has 4 parts (team1:team2|team1score:team2score) sets valid variable to true
            if (gameScores.length == 4) {
                String team1 = gameScores[0];
                String team2 = gameScores[1];

                int team1score = Integer.parseInt(gameScores[2]);
                int team2score = Integer.parseInt(gameScores[3]);

                if (team1score > team2score) {
                    valid = true;
                    System.out.printf("Winner: %s", team1);
                } else if (team2score > team1score) {
                    valid = true;
                    System.out.printf("Winner: %s", team2);
                } else {
                    valid = true;
                    System.out.print("Winner: It's a tie!");
                }
            } else {
                System.out.println("Invalid input! (team1:team2|team1score:team2score)");
            }

        }

    }

}
