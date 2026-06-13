import java.util.*;
public class Main {
    static String[] subjects;
    static int[] hours;
    static String[][] timetable;
    static int rows, cols;
    static boolean generate(int row, int col) {
        if (row == rows) {
            return true;
        }
        int nextRow = row;
        int nextCol = col + 1;
        if (nextCol == cols) {
            nextRow++;
            nextCol = 0;
        }
        for (int i = 0; i < subjects.length; i++) {
         if (hours[i] > 0) {
        if (col > 0 &&
            timetable[row][col - 1] != null &&
            timetable[row][col - 1].equals(subjects[i])) {
            continue;
        }
        timetable[row][col] = subjects[i];
        hours[i]--;

        if (generate(nextRow, nextCol)) {
            return true;
        }
        hours[i]++;
        timetable[row][col] = null;
    }
}
        return false;
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();
        subjects = new String[n];
        hours = new int[n];
        int totalHours = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter subject " + (i + 1) + ": ");
            subjects[i] = sc.nextLine();
            System.out.print("Required periods for " + subjects[i] + ": ");
            hours[i] = sc.nextInt();
            sc.nextLine();
            totalHours += hours[i];
        }
        System.out.print("Enter number of days: ");
        rows = sc.nextInt();
        System.out.print("Enter periods per day: ");
        cols = sc.nextInt();
        if (rows * cols != totalHours) {
            System.out.println("Total slots must equal total required periods.");
            return;
        }
        timetable = new String[rows][cols];
        if (generate(0, 0)) {
        System.out.println("\nGenerated Timetable:");
            for (int i = 0; i < rows; i++) {
                System.out.print("Day " + (i + 1) + ": ");
                for (int j = 0; j < cols; j++) {
                    System.out.print(timetable[i][j] + "\t");
                }
                System.out.println();
            }

        } else {
            System.out.println("No valid timetable possible.");
        }
        sc.close();
    }
}