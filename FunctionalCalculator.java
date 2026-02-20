import java.util.function.BiFunction;

public class FunctionalCalculator {

    public static Integer calculate(int num1, int num2,
                                    BiFunction<Integer, Integer, Integer> operation) {

        return operation.apply(num1, num2);
    }

    // operations
    public static Integer add(Integer a, Integer b) {
        return a + b;
    }

    public static Integer subtract(Integer a, Integer b) {
        return a - b;
    }

    public static Integer multiply(Integer a, Integer b) {
        return a * b;
    }

    public static Integer divide(Integer a, Integer b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}