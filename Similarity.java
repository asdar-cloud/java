/* Дана целочисленная матрица размера A(n,m), элементы которой
могут принимать значения от 0 до 10. Коэффициентом похожести строк
назовем количество чисел из пересечения множеств, составленных из этих
строк. Отсортировать строки матрицы по степени похожести с k-ой строкой.
Уточним, пусть есть две строки {1, 1, 3, 1, 27, 2, 3, 3}{1, 1, 3, 44, 1, 1, 21, 22}.
Составим множества, составленные их этих строк. {1, 3, 27, 2}{1, 3, 44, 21, 22}.
Совпадают числа 1 и 3. Коэффициент похожести строк равен двум.*/

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;


public class Similarity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = readPositiveInt(scanner, "Enter the number of rows: ");
        int m = readPositiveInt(scanner, "Enter the number of columns: ");

        int[][] matrix = fillMatrix(scanner, n, m);

        System.out.printf("%nOriginal matrix:%n");
        printMatrix(matrix);

        int k = readIntInRange(scanner, 0, n - 1, 
                String.format("Enter the row index for comparison (0 to %d): ", n - 1));

        int[] targetRow = matrix[k];

        Arrays.sort(matrix, (rowA, rowB) -> {
            int simA = getSimilarity(rowA, targetRow);
            int simB = getSimilarity(rowB, targetRow);
            return Integer.compare(simB, simA);
        });

        System.out.printf("%nSorted matrix (descending by similarity to row %d):%n", k);
        for (int[] row : matrix) {
            int similarity = getSimilarity(row, targetRow);
            System.out.printf("%s  Similarity: %d%n", Arrays.toString(row), similarity);
        }

        scanner.close();
    }

    public static int readIntInRange(Scanner scanner, int min, int max, String prompt) {
        int value;
        while (true) {
            System.out.printf("%s", prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.next();
            }
            System.out.printf("Invalid input! Please enter an integer between %d and %d.%n", min, max);
        }
    }

    public static int readPositiveInt(Scanner scanner, String prompt) {
        int value;
        while (true) {
            System.out.printf("%s", prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value > 0) {
                    return value;
                }
            } else {
                scanner.next();
            }
            System.out.printf("Invalid input! Please enter a positive integer (> 0).%n");
        }
    }

    public static int[][] fillMatrix(Scanner scanner, int n, int m) {
        int[][] matrix = new int[n][m];

        System.out.printf("%nSelect the matrix filling method:%n");
        System.out.printf("1 — Random numbers (0 to 10)%n");
        System.out.printf("2 — Console input%n");
        
        int choice = readIntInRange(scanner, 1, 2, "Your choice (1 or 2): ");

        if (choice == 1) {
            Random random = new Random();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matrix[i][j] = random.nextInt(11);
                }
            }
        } else {
            System.out.printf("Enter the matrix elements (%d values):%n", n * m);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    while (!scanner.hasNextInt()) {
                        System.out.printf("Invalid element at [%d][%d]! Enter an integer: ", i, j);
                        scanner.next();
                    }
                    matrix[i][j] = scanner.nextInt();
                }
            }
        }

        return matrix;
    }

    public static int getSimilarity(int[] row1, int[] row2) {
        Set<Integer> set1 = new HashSet<>();
        for (int val : row1) {
            set1.add(val);
        }

        Set<Integer> set2 = new HashSet<>();
        for (int val : row2) {
            set2.add(val);
        }

        set1.retainAll(set2);
        return set1.size();
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.printf("%s%n", Arrays.toString(row));
        }
    }
}