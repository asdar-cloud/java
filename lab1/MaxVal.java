//Для каждого числа из заданной последовательности натуральных чисел
//определить максимальную цифру и подсчитать, сколько раз она в нём встречается.
import java.util.Scanner;

public class MaxVal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Enter the sequence: ");
        String seq = scanner.nextLine();
        int counter = 0;
        int maxVal = Integer.MIN_VALUE;

        Scanner lineScanner = new Scanner(seq);
        while (lineScanner.hasNextInt()) {
        int p = lineScanner.nextInt();
        
        if (p > maxVal) {
            maxVal = p;
            counter = 1;
        }
        else if (p == maxVal) {
            counter++;
        }
        }
        scanner.close();
        lineScanner.close();
        System.out.printf("Max value is %d. It appears %d times", maxVal, counter);
    }
}
