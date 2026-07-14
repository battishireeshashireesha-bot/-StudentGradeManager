import java.util.Scanner;

public class StudentGradeManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=================================");

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        String[] names = new String[n];
        double[] grades = new double[n];

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter Grade: ");
            grades[i] = sc.nextDouble();
            sc.nextLine(); // Consume newline
        }

        // Display report
        System.out.println("\n=================================");
        System.out.println("        STUDENT REPORT");
        System.out.println("=================================");
        System.out.printf("%-20s %-10s\n", "Student Name", "Grade");
        System.out.println("---------------------------------");

        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.printf("%-20s %.2f\n", names[i], grades[i]);
            total += grades[i];
        }

        double average = total / n;

        System.out.println("---------------------------------");
        System.out.printf("Average Grade: %.2f\n", average);

        if (average >= 90) {
            System.out.println("Performance: Excellent");
        } else if (average >= 75) {
            System.out.println("Performance: Good");
        } else if (average >= 50) {
            System.out.println("Performance: Average");
        } else {
            System.out.println("Performance: Needs Improvement");
        }

        sc.close();
    }
}