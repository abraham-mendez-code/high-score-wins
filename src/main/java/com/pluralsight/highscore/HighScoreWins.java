package com.pluralsight.highscore;

import java.util.Scanner;

public class HighScoreWins {

    public static Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) {

        // this is the loop control variable
        boolean valid = false;

        // if the input is not valid then continue the loop
        while (!valid) {

            // this uses System.out.print to ask for a game score
            System.out.print("Please enter a game score: ");
            String gameScoreRaw = userInput.nextLine();

            // this uses .split to split the input into parts
            String[] gameScores = gameScoreRaw.split("[:|]");

            // if the input has 4 parts (team1:team2|team1score:team2score) do this
            if (gameScores.length == 4) {
                // set team1 and team2 variables to the first 2 elements in the array
                String team1 = gameScores[0];
                String team2 = gameScores[1];

                // the input is valid then the loop can end
                valid = true;

                // declare and initialize int variables to store team score for each team
                int team1score = Integer.parseInt(gameScores[2]);
                int team2score = Integer.parseInt(gameScores[3]);

                // Check which team has the highest score
                if (team1score > team2score) {
                    // if team 1 has more points than team 2 then team 1 wins
                    System.out.printf("Winner: %s", team1);
                } else if (team2score > team1score) {
                    // if team 2 has more points than team 1 then team 2 wins
                    System.out.printf("Winner: %s", team2);
                } else {
                    // if neither is greater than the other it's a tie
                    System.out.print("Winner: It's a tie!");
                }
            } else {
                // if input does not have 4 parts its invalid
                System.out.println("Invalid input! (team1:team2|team1score:team2score)");
            }

        }

    }

}
