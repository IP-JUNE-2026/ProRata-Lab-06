import java.util.Scanner;

public class import java.util.Scanner;

public class it26201329Lab6Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int count = 0;
        double sumOfSquares = 0;
        double rms;

        System.out.println(
            "Enter positive integers (terminate input with -99):"
        );

        while (true) {
            System.out.print("Enter a number: ");
            number = input.nextInt();

            if (number == -99) {
                break;
            }

            if (number <= 0) {
                System.out.println(
                    "Invalid input. Please enter a positive integer "
                    + "or -99 to terminate"
                );
                continue;
            }

            sumOfSquares += (double) number * number;
            count++;
        }

        if (count > 0) {
            rms = Math.sqrt(sumOfSquares / count);
            System.out.println(
                "\nThe Root Mean Square (RMS) is: " + rms
            );
        } else {
            System.out.println("No positive numbers were entered.");
        }

        input.close();
    }
} {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int count = 0;
        double sumOfSquares = 0;
        double rms;

        System.out.println(
            "Enter positive integers (terminate input with -99):"
        );

        while (true) {
            System.out.print("Enter a number: ");
            number = input.nextInt();

            if (number == -99) {
                break;
            }

            if (number <= 0) {
                System.out.println(
                    "Invalid input. Please enter a positive integer "
                    + "or -99 to terminate"
                );
                continue;
            }

            sumOfSquares += (double) number * number;
            count++;
        }

        if (count > 0) {
            rms = Math.sqrt(sumOfSquares / count);
            System.out.println(
                "\nThe Root Mean Square (RMS) is: " + rms
            );
        } else {
            System.out.println("No positive numbers were entered.");
        }

        input.close();
    }
}