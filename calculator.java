import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a, b, result = 0;
        boolean validOperation = true;

        System.out.println("Welcome to Tulsi's calculator\n");
        System.out.println("Enter first number");
        a = scanner.nextDouble();

        System.out.println("Enter the operator (+, -, *, /)");
        char operator = scanner.next().charAt(0);

        System.out.println("Enter second number");
        b = scanner.nextDouble();

        if (operator == '+') {
            result = a + b;
        } else if (operator == '-') {
            result = a - b;
        } else if (operator == '*') {
            result = a * b;
        } else if (operator == '/') {
            if (b != 0) {
                result = a / b;
            } else {
                System.out.println("Error! Division by zero.");
                validOperation = false;
            }
        } else {
            System.out.println("Invalid operator.");
            validOperation = false;
        }

        if (validOperation) {
            System.out.println("The result is: " + result);
        }
    }
}
