import java.util.Scanner;

public class VarianceStdDev {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n;
        double sum = 0;
        double mean;
        double variance = 0;
        double stdDev;

        System.out.print("Enter number of values: ");
        n = input.nextInt();

        double[] numbers = new double[n];

        for(int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            numbers[i] = input.nextDouble();
            sum = sum + numbers[i];
        }

        mean = sum / n;

        for(int i = 0; i < n; i++) {
            variance = variance + Math.pow(numbers[i] - mean, 2);
        }

        variance = variance / n;

        stdDev = Math.sqrt(variance);

        System.out.println("Mean = " + mean);
        System.out.println("Variance = " + variance);
        System.out.println("Standard Deviation = " + stdDev);
    }
}
