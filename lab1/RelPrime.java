// Найти все числа из заданной последовательности целых чисел, взаимно простые
// с заданным числом p. Взаимно простые числа — это два числа, для которых НОД
// (наибольший общий делитель) равен единице.
import java.util.Scanner;

public class RelPrime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter the number to compare with: ");
        int p = scanner.nextInt();
        scanner.nextLine();

        System.out.printf("Enter the sequence: ");
        String seq = scanner.nextLine();

        Scanner lineScanner = new Scanner(seq);
        while (lineScanner.hasNextInt()) {
            int c = lineScanner.nextInt();
            if (GCD(p, c) == 1) {
                System.out.printf("%d  ", c);
            }
        }
        lineScanner.close();
        scanner.close();

        System.out.printf("are relatively prime to %d%n", p);
    }

    public static int GCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}