import java.util.Scanner;

public class IT25102138Lab6Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double sumOfSquares = 0;

        int count = 0;

        System.out.println("Enter positive integers (terminate input with -99):");

        while (true) {

            // Get a number from the user
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number == -99) {
                break;
            }

            // Check whether the number is negative
            if (number < 0) {
                System.out.println(
                    "Invalid input. Please enter a positive integer or -99 to terminate"
                );
                continue;
            }

            sumOfSquares = sumOfSquares + (number * number);
            count++;
        }

        // Calculate RMS
        if (count > 0) {
            double rms = Math.sqrt(sumOfSquares / count);

            // Display the RMS
            System.out.println("The Root Mean Square (RMS) is: " + rms);
        } else {
            System.out.println("No numbers were entered.");
        }
    }
}