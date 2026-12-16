@FunctionalInterface
interface Calculator {
    double calculate(double firstNumber, double secondNumber);
}

public class CalculatorLambda {
    public static void main(String[] args) {
        double firstNumber = 20;
        double secondNumber = 5;

        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;
        Calculator division = (a, b) -> a / b;

        System.out.println("First Number  : " + firstNumber);
        System.out.println("Second Number : " + secondNumber);
        System.out.println("Addition      : " + addition.calculate(firstNumber, secondNumber));
        System.out.println("Subtraction   : " + subtraction.calculate(firstNumber, secondNumber));
        System.out.println("Multiplication: " + multiplication.calculate(firstNumber, secondNumber));

        if (secondNumber != 0) {
            System.out.println("Division      : " + division.calculate(firstNumber, secondNumber));
        } else {
            System.out.println("Division      : Cannot divide by zero");
        }
    }
}
