import java.util.Scanner;

public class IT25102138Lab6Q1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get a number from the user
        System.out.print("Enter a number: ");
        double number = input.nextDouble();

        // Calculate the square of the number
        double square = number * number;

        // Calculate the square root of the number
        double squareRoot = Math.sqrt(number);

        // Display the results
        System.out.println("The square of " + number + " is : " + square);
        System.out.println("The square root of " + number + " is : " + squareRoot);
    }
}