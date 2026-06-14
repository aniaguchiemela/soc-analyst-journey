import java.util.Scanner;

public class FactorialProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        long factorial = 1;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        for(int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }

        System.out.println("Factorial of " + number + " = " + factorial);

    }
}
