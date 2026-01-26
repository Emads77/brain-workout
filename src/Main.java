package example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        OperatorFactory operatorFactory = new OperatorFactory();
        UserInterface userInterface = new UserInterface(new Scanner(System.in));
        RandomNumberGenerator randomNumberGenerator = new RandomNumberGenerator();


            Game game = new Game(randomNumberGenerator, userInterface, operatorFactory);
            System.out.println("the path is " + System.getProperty("user.dir"));

                game.start();

        }

    }