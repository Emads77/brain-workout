package example;

import java.util.Scanner;

public class UserInterface {
    Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }


    public void displayQuestion(int num1, String operator, int num2) {
        System.out.println("What is the result of " + num1 + " " + operator + " " + num2 + "?");
    }

    public void displayCorrect() {
        System.out.println("Correct!");
    }

    public void displayGameOver(int score) {
        System.out.println("Wrong! Your total score was " + score);
    }

    public void displayCorrectAnswer(int answer) {
        System.out.println("The correct answer was " + answer);
    }

    public void promptToContinue() {
        System.out.println("Would you like to keep playing? yes? (y), No? (n)  ");
    }



    public boolean replyToContinue() {
        //so i have two options in here, either add the user answer as an arguemnt and read it from the main,
        // or just read the answer as input and work on it, which appraoch is better?
        char answer = this.scanner.nextLine().charAt(0);
        if (answer == 'y') {
            return true;
        } else if (answer == 'n') {
            System.out.println("Goodbye you quitter!!!!");
            return false;
        }
        throw new Error("the answer must be either y or n, nothing else ");
    }

    public int getUserInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number:");
            }
        }
    }

}
