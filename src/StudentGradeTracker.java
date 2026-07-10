import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentMarks.add(marks);
        }

        int total = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);

        for (int mark : studentMarks) {
            total += mark;

            if (mark > highest)
                highest = mark;

            if (mark < lowest)
                lowest = mark;
        }

        double average = (double) total / n;

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Name\t\tMarks");

        for (int i = 0; i < n; i++) {
            System.out.println(studentNames.get(i) + "\t\t" + studentMarks.get(i));
        }

        System.out.println("------------------------------------");
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        sc.close();
    }
}