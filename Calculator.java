import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    boolean keepRunning = true;

    while (keepRunning) {
        System.out.println("\n1 - Add \n2 - Subtract \n3 - Multiply \n4 - Divide \n5 - Exit");
        System.out.print("Choose Operator (1-5): ");
        int operator = scanner.nextInt();

        if (operator == 5) {
            System.out.println("Exiting calculator. Goodbye!");
            keepRunning = false;
            continue;
        }

        System.out.print("Enter first number: ");
        double n1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double n2 = scanner.nextDouble();

        double result = 0;
        boolean validOperation = true;

        switch (operator) {
            case 1:
                result = n1 + n2;
                break;
            case 2:
                result = n1 - n2;
                break;
            case 3:
                result = n1 * n2;
                break;
            case 4:
                if (n2 != 0) {
                    result = n1 / n2;
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                    validOperation = false;
                }
                break;
            default:
                System.out.println("Invalid choice. Please select 1 to 5.");
                validOperation = false;
        }

        if (validOperation) {
            System.out.println("Result is: " + result);
        }
    }

    scanner.close();
}
}

