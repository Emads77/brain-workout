package example;

import example.operations.MathOperation;

public class Game {

    private RandomNumberGenerator randomNumberGenerator;
    private final UserInterface userInterface;
    OperatorFactory operatorFactory;

    private int score = 0;


    public Game(RandomNumberGenerator randomNumberGenerator, UserInterface userInterface, OperatorFactory operatorFactory) {
        this.randomNumberGenerator = randomNumberGenerator;
        this.userInterface = userInterface;
        this.operatorFactory = operatorFactory;
        this.score = 0;
    }


    public void start() {
        boolean isRunning = true;

            while (isRunning) {
                int randomNum1 = randomNumberGenerator.getRandomNum(500);
                int randomNum2 = randomNumberGenerator.getRandomNum(1000);
                MathOperation getOperator = OperatorFactory.getOperator(operatorFactory.getRandomOperator());

                userInterface.displayQuestion(randomNum1, getOperator.getOperationSymbol(), randomNum2);


                int userAnswer = userInterface.getUserInput();
                int correctAnswer = getOperator.calculate(randomNum1, randomNum2);

                if (evaluateAnswer(userAnswer, correctAnswer)) {
                    userInterface.displayCorrect();
                    score++;
                } else {
                    userInterface.displayGameOver(score);
                    userInterface.displayCorrectAnswer(correctAnswer);
                    userInterface.promptToContinue();

                    if (!userInterface.replyToContinue()) {
                        isRunning = false;
                    }
                }

            }
    }

    public boolean evaluateAnswer(int answer, int result) {
        return answer == result;
    }


}
