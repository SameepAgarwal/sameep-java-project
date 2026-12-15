package org.project.practice;

import org.project.common.InputMethods;

public class NumberGuessGame {
    public void playGame(){
        System.out.println("Welcome to the guess game...!");
        //Randon number between [1 - 101)
        int guessedNumber = (int)((Math.random())*100) + 1;
        do{
            //System.out.println("Enter the number between 1 and 100 and if you want to exit input -1");
            int inputNum = InputMethods.readIntInput("Enter the number", 1 , 100, -1 );
            if (inputNum == -1) {
                System.out.println("\nThanks for Playing Guess game. Exited..!");
                return;
            }
            if(inputNum > guessedNumber) System.out.println("Guessed number is larger.");
            else if(inputNum < guessedNumber) System.out.println("Guessed number is smaller");
            else {
                System.out.println("Congragulations you have guessed the number");
                break;
            }
        }while(true);
    }
}
