package example.operations;

public class Subtraction implements MathOperation {
    @Override
    public int calculate(int num1, int num2) {
        return  num1-num2;
    }

    @Override
    public String getOperationSymbol() {
        return "-";
    }
}
