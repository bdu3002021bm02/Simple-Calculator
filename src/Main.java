import java.util.Scanner;

public class Main {

    // Add
    public static double add(double first, double second) {
        return first + second;
    }

    // Sub
    public static double subtract(double first, double second) {
        return first - second;
    }

    // Multiply
    public static double multiply(double first, double second) {
        return first * second;
    }

    // Div
    public static double divide(double first, double second) {
        if (second == 0) {
            System.out.println("Error! Division by zero.");
            System.out.println("Excepting ArithmeticException Showing!");
            return 0;
        }
        return first / second;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean Repeat = true;

        while (Repeat) {
            System.out.println("\nCalculator");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Choose an operation 1 to 5 : ");
            int choice = scanner.nextInt();

            if (choice == 5) {
               Repeat = false;
                System.out.println("Exiting calculator! Thankyou For Using!");
                continue;
            }

            System.out.print("Enter first number: ");
            double first = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double second = scanner.nextDouble();

            double result = 0;

            switch (choice) {
                case 1:
                    result = add(first, second);
                    break;
                case 2:
                    result = subtract(first, second);
                    break;
                case 3:
                    result = multiply(first, second);
                    break;
                case 4:
                    result = divide(first, second);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    continue;
            }

            System.out.println("Result: " + result);
        }

        scanner.close();
    }
}