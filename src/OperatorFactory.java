package example;

import example.operations.Addition;
import example.operations.MathOperation;
import example.operations.Subtraction;

import java.util.*;

public class OperatorFactory {
    private static final Map<String, MathOperation> operators = new HashMap<>();
    static {
        operators.put("+", new Addition());
        operators.put("-",new Subtraction());
    }
    Random random= new Random();

    public static MathOperation getGetOperator(String operator) {
        return operators.getOrDefault(operator,null);
    }

    public static String[] operatorsSymbol() {
        return operators.keySet().toArray(String[]::new);
    }

    public String getRandomOperator() {
        List<String> operatorKeys = new ArrayList<>(operators.keySet());
        int randomIndex = random.nextInt(operatorKeys.size());
        return operatorKeys.get(randomIndex);
    }

   public static String getRandomOperatorStream(){
        return operators.keySet()
                .stream()
                .skip(new Random().nextInt(operators.size()))
                .findFirst()
                .orElse(null);
   }

}
