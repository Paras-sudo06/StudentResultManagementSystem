package org.example;

import java.util.*;

public class App {

    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static DatabaseManager db = new DatabaseManager();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Student Result Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students (Local)");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. View Database Records");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: readDatabase(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid option!");
            }
        }
    }

    // ADD STUDENT
    static void addStudent() {
        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        Student s = new Student(name, course);
        list.add(s);

        db.addStudent(s);   // DB insert

        System.out.println("Student added successfully!\n");
    }

    // VIEW LOCAL LIST
    static void viewStudents() {
        System.out.println("\n--- Student List (Local Collection) ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // UPDATE STUDENT
    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String newName = sc.nextLine();

        System.out.print("New Course: ");
        String newCourse = sc.nextLine();

        // Update in database
        db.updateStudent(id, newName, newCourse);

        System.out.println("Updated Successfully!");
    }

    // DELETE STUDENT
    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        db.deleteStudent(id);  // DB delete

        list.removeIf(s -> s.getId() == id);

        System.out.println("Deleted Successfully!");
    }

    // READ DATABASE
    static void readDatabase() {
        System.out.println("\n--- Database Records ---");
        db.getAllStudents().forEach(System.out::println);
    }
}
