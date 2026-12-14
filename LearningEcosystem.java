import java.util.ArrayList;
import java.util.Scanner;

public class LearningEcosystem {

    // Student class (Data Model)
    static class Student {
        int id;
        String name;
        String course;

        Student(int id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
        }

        void display() {
            System.out.println("ID: " + id + " | Name: " + name + " | Course: " + course);
        }
    }

    // Main list jo students ko store karegi
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   🌱 Welcome to Learning Ecosystem 🌱   ");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // newline clear karne ke liye

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Thank you for using Learning Ecosystem! Goodbye 👋");
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    // 1. Add Student
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        students.add(new Student(id, name, course));
        System.out.println("✅ Student added successfully!");
    }

    // 2. View All Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("📭 No students found in the ecosystem.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            s.display();
        }
    }

    // 3. Search Student
    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = scanner.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("🔍 Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }

    // 4. Delete Student
    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("🗑️ Student deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }
}
