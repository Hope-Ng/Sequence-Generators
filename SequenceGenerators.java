import java.util.ArrayList;
import java.util.Scanner;

public class SequenceGenerators {
    public static ArrayList<Double> arithmeticSequence(double first, double difference, int terms) {
        ArrayList<Double> sequence = new ArrayList<>();

        for (int i = 0; i < terms; i++) {
            sequence.add(first + i * difference);
        }

        return sequence;
    }

    public static ArrayList<Double> geometricSequence(double first, double ratio, int terms) {
        ArrayList<Double> sequence = new ArrayList<>();

        for (int i = 0; i < terms; i++) {
            sequence.add(first * Math.pow(ratio, i));
        }

        return sequence;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sequence Generator");
        System.out.println("1. Arithmetic Sequence");
        System.out.println("2. Geometric Sequence");

        System.out.print("Choose 1 or 2: ");
        int choice = scanner.nextInt();

        System.out.print("Enter the first term: ");
        double first = scanner.nextDouble();

        System.out.print("Enter the number of terms: ");
        int terms = scanner.nextInt();

        if (choice == 1) {

            System.out.print("Enter the common difference: ");
            double difference = scanner.nextDouble();

            ArrayList<Double> sequence =
                    arithmeticSequence(first, difference, terms);

            System.out.println("Arithmetic Sequence: " + sequence);

            double sum = 0;

            for (double num : sequence) {
                sum += num;
            }

            System.out.println("Sum: " + sum);

        } else if (choice == 2) {

            System.out.print("Enter the common ratio: ");
            double ratio = scanner.nextDouble();

            ArrayList<Double> sequence =
                    geometricSequence(first, ratio, terms);

            System.out.println("Geometric Sequence: " + sequence);

            double product = 1;

            for (double num : sequence) {
                product *= num;
            }

            System.out.println("Product: " + product);

        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}