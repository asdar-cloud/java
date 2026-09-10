// Для каждого числа из заданной последовательности натуральных чисел
// определить, равна ли его первая цифра 5 и все цифры различны.

import java.util.Scanner;

public class Comp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the sequence of numbers: ");
        String seq = scanner.nextLine();

        Scanner lineScanner = new Scanner(seq);

        while (lineScanner.hasNextInt()) {
            int p = lineScanner.nextInt();

            boolean isFirstFive = startsWithFive(p);
            boolean isAllUnique = hasUniqueDigits(p);

            if (isFirstFive && isAllUnique) {
                System.out.printf("Number %d meets all criteria (starts with 5 and all digits are distinct)%n", p);
            } 
            else {
                System.out.printf("Number %d does NOT meet criteria (first is 5: %b, unique digits: %b)%n", p, isFirstFive, isAllUnique);
            }
        }

        lineScanner.close();
        scanner.close();
    }

    public static boolean startsWithFive(int number) {
        int temp = number;
        while (temp >= 10) {
            temp /= 10;
        }
        return temp == 5;
    }

    public static boolean hasUniqueDigits(int number) {
        boolean[] seenDigits = new boolean[10]; 
        int temp = number;

        while (temp > 0) {
            int digit = temp % 10; 

            if (seenDigits[digit]) {
                return false;
            }

            seenDigits[digit] = true;
            temp /= 10;
        }

        return true;
    }

}
