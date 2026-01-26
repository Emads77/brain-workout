package example;

import example.operations.Addition;
import example.operations.MathOperation;
import example.operations.Subtraction;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class OperatorFactory {
    private static final Map<String, MathOperation> operators = new HashMap<>();
    static {
        operators.put("+", new Addition());
        operators.put("-",new Subtraction());
    }
    private static final List<String> OPERATOR_KEYS = List.copyOf(operators.keySet());

    public static MathOperation getOperator(String operator) {
        MathOperation op = operators.get(operator);
        if(op== null){
            throw new IllegalArgumentException("Unknown operator: " + operator);
        }
        return op;
    }

    public static String[] getAvailableOperators() {
        return operators.keySet().toArray(String[]::new);
    }

    public static String getRandomOperator() {
        int randomIndex = ThreadLocalRandom.current().nextInt(OPERATOR_KEYS.size());
        return OPERATOR_KEYS.get(randomIndex);
    }

}
