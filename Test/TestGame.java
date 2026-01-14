import example.operations.Addition;
import example.operations.MathOperation;
import example.operations.Subtraction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import example.*;

public class TestGame {


    @Test
    void testAddition(){
        Addition addition = new Addition();
        Assertions.assertEquals(6,addition.calculate(3,3));
    }

    @Test
    void testSubtraction(){
        Subtraction subtraction = new Subtraction();
        Assertions.assertEquals(10,subtraction.calculate(20,10));
    }

    @Test
    void testGetRandomNum() {
        RandomNumberGenerator rng = new RandomNumberGenerator();
        int bound = 100;

        for (int i = 0; i < 100; i++) {
            int result = rng.getRandomNum(bound);
            Assertions.assertTrue(result >= 0 && result < bound, "Random number should be within the specified range.");
        }
    }
    @Test
    void testGetRandomOperator() {
        OperatorFactory factory = new OperatorFactory();

        for (int i = 0; i < 10; i++) {
            MathOperation operator = OperatorFactory.getGetOperator(factory.getRandomOperator());
            Assertions.assertNotNull(operator, "Operator should not be null.");
        }
    }

}
