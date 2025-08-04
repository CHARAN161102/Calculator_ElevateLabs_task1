import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        int operator;
        double n1, n2;
        System.out.println("1 - Add \n 2 - Subtract \n 3 - Multiply \n 4 - Divide");
        System.out.print("Choose Operator: ");
        Scanner scanner = new Scanner(System.in);
        operator = scanner.nextInt();
        System.out.print("Enter first number: ");
        n1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        n2 = scanner.nextDouble();
        double result = 0;
        switch (operator){
            case 1 :
                result = n1 + n2;
                break;
            case 2 :
                result = n1 - n2;
                break;
            case 3 :
                result = n1 * n2;
                break;
            case 4 :
                result = n1 / n2;
                break;
            default:
                System.out.println("Invalid choice. Please select between 1 and 5.");
                continue;
        }
        System.out.println("Result is : " + result);
        scanner.close();
    }
}

