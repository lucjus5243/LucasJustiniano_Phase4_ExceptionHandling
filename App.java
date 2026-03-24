import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    // Student name
    static String studentName = "Lucas Justiniano";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean keepRunning = true;

        printHeader();
        printWelcomeMessage();

        while (keepRunning) {
            double firstNumber = getNumber(input, "Enter the first number: ");
            double secondNumber = getSecondNumber(input);

            double result = divideNumbers(firstNumber, secondNumber);
            System.out.println("Result: " + result);

            keepRunning = askToContinue(input);
        }

        printClosingMessage();
        input.close();
    }

    // Prints the project heading
    public static void printHeader() {
        System.out.println("Project Week 4 - Exception Handling");
        System.out.println("Student: " + studentName);
        System.out.println("-----------------------------------");
    }

    // Prints welcome instructions
    public static void printWelcomeMessage() {
        System.out.println("Welcome to the calculator division app.");
        System.out.println("You will enter two numbers, and the program will divide the first by the second.");
        System.out.println("The program will handle invalid entries and allow you to try again.");
        System.out.println();
    }

    // Gets a valid number from the user
    public static double getNumber(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return input.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.nextLine(); // clears bad input
            }
        }
    }

    // Gets a valid second number that is not zero
    public static double getSecondNumber(Scanner input) {
        while (true) {
            try {
                System.out.print("Enter the second number: ");
                double secondNumber = input.nextDouble();

                if (secondNumber == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }

                return secondNumber;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.nextLine(); // clears bad input
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Performs division
    public static double divideNumbers(double firstNumber, double secondNumber) {
        return firstNumber / secondNumber;
    }

    // Asks the user if they want to continue
    public static boolean askToContinue(Scanner input) {
        while (true) {
            System.out.print("Would you like to perform another division? (yes/no): ");
            input.nextLine(); // clear leftover newline
            String choice = input.nextLine().trim().toLowerCase();

            if (choice.equals("yes") || choice.equals("y")) {
                System.out.println();
                return true;
            } else if (choice.equals("no") || choice.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid choice. Please enter yes or no.");
            }
        }
    }

    // Prints closing message
    public static void printClosingMessage() {
        System.out.println();
        System.out.println("Thank you for using the calculator application.");
        System.out.println("Goodbye!");
    }
}