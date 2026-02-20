
import java.util.Scanner;
import java.util.function.BiFunction;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = input.nextInt();

        System.out.print("Enter second number: ");
        int b = input.nextInt();

        BiFunction<Integer, Integer, Integer> add = FunctionalCalculator::add;
        BiFunction<Integer, Integer, Integer> sub = FunctionalCalculator::subtract;
        BiFunction<Integer, Integer, Integer> mul = FunctionalCalculator::multiply;
        BiFunction<Integer, Integer, Integer> div = FunctionalCalculator::divide;

        System.out.println("Addition: " + a + " + " + b + " = " +
                FunctionalCalculator.calculate(a, b, add));

        System.out.println("Subtraction: " + a + " - " + b + " = " +
                FunctionalCalculator.calculate(a, b, sub));

        System.out.println("Multiplication: " + a + " * " + b + " = " +
                FunctionalCalculator.calculate(a, b, mul));

        try {
            System.out.println("Division: " + a + " / " + b + " = " +
                    FunctionalCalculator.calculate(a, b, FunctionalCalculator::divide));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        input.close();
    }
}