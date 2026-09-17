/* Дана матрица A(n,m), которая содержит результаты сдачи сессии
группы из n студентов по m-1 предметам. Первый столбец матрицы содержит
номер зачетки (шестизначное уникальное число). Каждый следующий столбец
содержит оценку студентов группы по определенному предмету. Отчислить
задолженников. Отсортировать студентов по среднему баллу сессии. */

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Session {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = readPositiveInt(scanner, "Enter number of students: ");
        int m = readIntInRange(scanner, 2, Integer.MAX_VALUE, 
                "Enter total columns m (1 for ID + at least 1 subject): ");

        int[][] matrix = fillMatrix(scanner, n, m);

        System.out.printf("%nOriginal session results (ID | Grades):%n");
        printMatrix(matrix);

        List<int[]> activeStudents = new ArrayList<>();
        for (int[] student : matrix) {
            if (!hasDebts(student)) {
                activeStudents.add(student);
            }
        }

        if (activeStudents.isEmpty()) {
            System.out.printf("%nAll students were expelled due to academic debt.%n");
            scanner.close();
            return;
        }

        activeStudents.sort((s1, s2) -> Double.compare(getAverageGrade(s2), getAverageGrade(s1)));

        System.out.printf("%nPassed students (sorted by GPA descending):%n");
        System.out.printf("%-12s | %-20s | %-8s%n", "Student ID", "Grades", "GPA");
        System.out.println("--------------------------------------------------");

        for (int[] student : activeStudents) {
            int studentId = student[0];
            int[] grades = Arrays.copyOfRange(student, 1, student.length);
            double gpa = getAverageGrade(student);

            System.out.printf("%-12d | %-20s | %-8.2f%n", studentId, Arrays.toString(grades), gpa);
        }

        scanner.close();
    }

    public static boolean hasDebts(int[] student) {
        for (int j = 1; j < student.length; j++) {
            if (student[j] < 4) {
                return true;
            }
        }
        return false;
    }

    public static double getAverageGrade(int[] student) {
        double sum = 0;
        int subjectCount = student.length - 1;

        for (int j = 1; j < student.length; j++) {
            sum += student[j];
        }

        return sum / subjectCount;
    }

    public static int[][] fillMatrix(Scanner scanner, int n, int m) {
        int[][] matrix = new int[n][m];

        System.out.printf("%nSelect the matrix filling method:%n");
        System.out.printf("1 — Random data%n");
        System.out.printf("2 — Console input%n");
        int choice = readIntInRange(scanner, 1, 2, "Your choice (1 or 2): ");

        if (choice == 1) {
            Random random = new Random();
            for (int i = 0; i < n; i++) {
                matrix[i][0] = 100000 + random.nextInt(900000);

                for (int j = 1; j < m; j++) {
                    matrix[i][j] = 2 + random.nextInt(9);
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                matrix[i][0] = readIntInRange(scanner, 100000, 999999, 
                        String.format("Enter 6-digit Student ID for student %d: ", i + 1));

                for (int j = 1; j < m; j++) {
                    matrix[i][j] = readIntInRange(scanner, 1, 10, 
                            String.format("  Enter grade for subject %d (1-10): ", j));
                }
            }
        }

        return matrix;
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
            System.out.printf("Invalid input! Enter an integer between %d and %d.%n", min, max);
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
            System.out.printf("Invalid input! Enter a positive integer (> 0).%n");
        }
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            int studentId = row[0];
            int[] grades = Arrays.copyOfRange(row, 1, row.length);
            System.out.printf("ID: %d | Grades: %s%n", studentId, Arrays.toString(grades));
        }
    }
}