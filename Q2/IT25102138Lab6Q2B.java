import java.util.Scanner;

public class IT25102138Lab6Q2B {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 1;

        String numbers = "";

        System.out.println("Please enter 10 numbers:");

        // Repeat until 10 numbers are entered
        while (count <= 10) {

            System.out.print("Enter number " + count + ": ");
            int number = input.nextInt();

            numbers = numbers + number + " ";

            count++;
        }

        // Display all entered numbers
        System.out.println();
        System.out.println("The numbers you entered are:");
        System.out.println(numbers);
    }
}