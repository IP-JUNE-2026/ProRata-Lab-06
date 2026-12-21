import java.util.Scanner;

public class IT26102734Lab6Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sumOfSquares = 0;
        int count = 0;

        System.out.print("Enter a positive number (-99 to stop): ");
        double number = input.nextDouble();

        while (number != -99) {
            if (number > 0) {
                sumOfSquares = sumOfSquares + (number * number);
                count++;
            } else {
                System.out.println("Please enter a positive number");
            }

            System.out.print("Enter a positive number (-99 to stop): ");
            number = input.nextDouble();
        }

        if (count > 0) {
            double rms = Math.sqrt(sumOfSquares / count);
            System.out.println("Root Mean Square: " + rms);
        } else {
            System.out.println("No positive numbers entered");
        }
    }
}
