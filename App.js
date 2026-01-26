// ==================== MathOperation Classes ====================
// Equivalent to your Java interface and implementations

class MathOperation {
    calculate(num1, num2) {
        throw new Error("Must implement calculate method");
    }

    getOperationSymbol() {
        throw new Error("Must implement getOperationSymbol method");
    }
}

class Addition extends MathOperation {
    calculate(num1, num2) {
        return num1 + num2;
    }

    getOperationSymbol() {
        return "+";
    }
}

class Subtraction extends MathOperation {
    calculate(num1, num2) {
        return num1 - num2;
    }

    getOperationSymbol() {
        return "-";
    }
}

// ==================== OperatorFactory ====================
class OperatorFactory {
    constructor() {
        this.operators = {
            "+": new Addition(),
            "-": new Subtraction()
        };
    }

    getOperator(symbol) {
        return this.operators[symbol] || null;
    }

    getRandomOperator() {
        const operatorKeys = Object.keys(this.operators);
        const randomIndex = Math.floor(Math.random() * operatorKeys.length);
        return operatorKeys[randomIndex];
    }
}

// ==================== RandomNumberGenerator ====================
class RandomNumberGenerator {
    getRandomNum(bound) {
        return Math.floor(Math.random() * bound);
    }
}

// ==================== Game Logic ====================
class Game {
    constructor() {
        this.randomNumberGenerator = new RandomNumberGenerator();
        this.operatorFactory = new OperatorFactory();
        this.score = 0;
        this.isRunning = false;
        this.currentQuestion = null;

        // Get DOM elements
        this.scoreDisplay = document.getElementById('score');
        this.questionDisplay = document.getElementById('question');
        this.answerInput = document.getElementById('answerInput');
        this.submitBtn = document.getElementById('submitBtn');
        this.startBtn = document.getElementById('startBtn');
        this.restartBtn = document.getElementById('restartBtn');
        this.quitBtn = document.getElementById('quitBtn');
        this.feedback = document.getElementById('feedback');
        this.inputBox = document.getElementById('inputBox');

        this.setupEventListeners();
    }

    setupEventListeners() {
        this.startBtn.addEventListener('click', () => this.start());
        this.submitBtn.addEventListener('click', () => this.submitAnswer());
        this.restartBtn.addEventListener('click', () => this.restart());
        this.quitBtn.addEventListener('click', () => this.quit());

        // Allow Enter key to submit answer
        this.answerInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.submitAnswer();
            }
        });
    }

    start() {
        this.score = 0;
        this.isRunning = true;
        this.updateScore();

        // Hide start button, show input box
        this.startBtn.style.display = 'none';
        this.inputBox.style.display = 'flex';
        this.quitBtn.style.display = 'inline-block';
        this.restartBtn.style.display = 'none';
        this.feedback.textContent = '';
        this.feedback.className = 'feedback';

        this.generateQuestion();
    }

    generateQuestion() {
        // Generate random numbers (equivalent to your Java code)
        const num1 = this.randomNumberGenerator.getRandomNum(500);
        const num2 = this.randomNumberGenerator.getRandomNum(1000);

        // Get random operator
        const operatorSymbol = this.operatorFactory.getRandomOperator();
        const operator = this.operatorFactory.getOperator(operatorSymbol);

        // Store current question
        this.currentQuestion = {
            num1: num1,
            num2: num2,
            operator: operator,
            correctAnswer: operator.calculate(num1, num2)
        };

        // Display question
        this.displayQuestion();

        // Clear and focus input
        this.answerInput.value = '';
        this.answerInput.focus();
    }

    displayQuestion() {
        const q = this.currentQuestion;
        this.questionDisplay.textContent =
            `What is ${q.num1} ${q.operator.getOperationSymbol()} ${q.num2}?`;
    }

    submitAnswer() {
        if (!this.isRunning) return;

        const userAnswer = parseInt(this.answerInput.value);

        // Validate input
        if (isNaN(userAnswer)) {
            this.showFeedback('Please enter a valid number!', 'incorrect');
            return;
        }

        // Evaluate answer
        if (this.evaluateAnswer(userAnswer, this.currentQuestion.correctAnswer)) {
            this.handleCorrectAnswer();
        } else {
            this.handleIncorrectAnswer();
        }
    }

    evaluateAnswer(userAnswer, correctAnswer) {
        return userAnswer === correctAnswer;
    }

    handleCorrectAnswer() {
        this.score++;
        this.updateScore();
        this.showFeedback('✅ Correct!', 'correct');

        // Generate next question after a short delay
        setTimeout(() => {
            this.feedback.textContent = '';
            this.generateQuestion();
        }, 1000);
    }

    handleIncorrectAnswer() {
        this.isRunning = false;

        const correctAnswer = this.currentQuestion.correctAnswer;
        this.showFeedback(
            `❌ Wrong! The correct answer was ${correctAnswer}. Your score: ${this.score}`,
            'incorrect'
        );

        // Show restart and quit buttons
        this.inputBox.style.display = 'none';
        this.quitBtn.style.display = 'none';
        this.restartBtn.style.display = 'inline-block';

        this.questionDisplay.textContent = 'Game Over! Would you like to play again?';
    }

    restart() {
        this.start();
    }

    quit() {
        this.isRunning = false;
        this.inputBox.style.display = 'none';
        this.quitBtn.style.display = 'none';
        this.startBtn.style.display = 'inline-block';
        this.restartBtn.style.display = 'none';

        this.questionDisplay.textContent = 'Thanks for playing! Click "Start Game" to play again.';
        this.showFeedback(`Final Score: ${this.score}`, 'correct');
    }

    updateScore() {
        this.scoreDisplay.textContent = this.score;
    }

    showFeedback(message, type) {
        this.feedback.textContent = message;
        this.feedback.className = `feedback ${type}`;
    }
}

// ==================== Initialize Game ====================
// This runs when the page loads (equivalent to your Main.java)
let game;

document.addEventListener('DOMContentLoaded', () => {
    game = new Game();
    console.log('Brain Workout Game Loaded! 🧠');
});