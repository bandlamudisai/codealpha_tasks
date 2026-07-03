import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Simple class to hold one student's info
    static class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student Grade");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(students, sc);
                    break;
                case 2:
                    showSummary(students);
                    break;
                case 3:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 3);

        sc.close();
    }

    // Add a new student's name and grade
    static void addStudent(ArrayList<Student> students, Scanner sc) {
        sc.nextLine(); // clear buffer
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        double grade;
        while (true) {
            System.out.print("Enter grade (0-100): ");
            grade = sc.nextDouble();
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade. Must be between 0 and 100.");
            } else {
                break;
            }
        }

        students.add(new Student(name, grade));
        System.out.println("Student added successfully!");
    }

    // Calculate and display average, highest, lowest, and full list
    static void showSummary(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found. Add some first!");
            return;
        }

        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;
        String topStudent = students.get(0).name;
        String bottomStudent = students.get(0).name;

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                topStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                bottomStudent = s.name;
            }
        }

        double average = total / students.size();

        System.out.println("\n---------- SUMMARY REPORT ----------");
        System.out.printf("%-20s %-10s%n", "Name", "Grade");
        System.out.println("-------------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s %-10.2f%n", s.name, s.grade);
        }
        System.out.println("-------------------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Grade  : %.2f%n", average);
        System.out.printf("Highest Grade  : %.2f (%s)%n", highest, topStudent);
        System.out.printf("Lowest Grade   : %.2f (%s)%n", lowest, bottomStudent);
        System.out.println("=====================================");
    }
}
