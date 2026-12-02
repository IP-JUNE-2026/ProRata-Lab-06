import java.util.Scanner;

public class IT25102138Lab6Q2C {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 1;

        int sum = 0;

        String numbers = "";

        System.out.println("Please enter 10 numbers:");

        // Loop 10 times to get 10 numbers
        while (count <= 10) {

            System.out.print("Enter number " + count + ": ");
            int number = input.nextInt();

            numbers = numbers + number + " ";

            sum = sum + number;

            count++;
        }

        // Calculate the average
        double average = (double) sum / 10;

        // Display all entered numbers
        System.out.println();
        System.out.println("The numbers you entered are:");
        System.out.println(numbers);
		
		System.out.println(" ");
		
        // Display the sum
        System.out.println("Sum of the numbers: " + sum);

        // Display the average
        System.out.println("Average of the numbers: " + average);
    }
}