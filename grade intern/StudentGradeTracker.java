import java.util.ArrayList;
import java.util.Scanner;


public class StudentGradeTracker {

   
    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    static ArrayList<Student> studentList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("=================================");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = -1;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    showSummaryReport();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting program. Bye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.\n");
            }
        }

        sc.close();
    }

    static void printMenu() {
        System.out.println("\n---- MENU ----");
        System.out.println("1. Add a student");
        System.out.println("2. View all students");
        System.out.println("3. Summary report (avg/highest/lowest)");
        System.out.println("4. Remove a student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name can't be empty.");
            return;
        }

        double marks;
        while (true) {
            System.out.print("Enter marks (0-100) for " + name + ": ");
            String input = sc.nextLine().trim();
            try {
                marks = Double.parseDouble(input);
                if (marks < 0 || marks > 100) {
                    System.out.println("Marks should be between 0 and 100.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("That's not a number, try again.");
            }
        }

        studentList.add(new Student(name, marks));
        System.out.println(name + " added successfully with marks " + marks);
    }

    static void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        System.out.println("\nName\t\tMarks");
        System.out.println("---------------------------");
        for (Student s : studentList) {
            System.out.println(s.name + "\t\t" + s.marks);
        }
    }

    static void showSummaryReport() {
        if (studentList.isEmpty()) {
            System.out.println("No data to show. Add some students first.");
            return;
        }

        double total = 0;
        double highest = studentList.get(0).marks;
        double lowest = studentList.get(0).marks;
        String topperName = studentList.get(0).name;
        String lowestName = studentList.get(0).name;

        for (Student s : studentList) {
            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topperName = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestName = s.name;
            }
        }

        double average = total / studentList.size();

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.println("Total students   : " + studentList.size());
        System.out.printf("Average marks    : %.2f%n", average);
        System.out.println("Highest marks    : " + highest + " (" + topperName + ")");
        System.out.println("Lowest marks     : " + lowest + " (" + lowestName + ")");
        System.out.println("=====================================");

        System.out.println("\nFull list:");
        for (Student s : studentList) {
            System.out.println("- " + s.name + " : " + s.marks);
        }
    }

    static void deleteStudent() {
        if (studentList.isEmpty()) {
            System.out.println("Nothing to delete, list is empty.");
            return;
        }

        System.out.print("Enter name of student to remove: ");
        String name = sc.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).name.equalsIgnoreCase(name)) {
                studentList.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(name + " removed from the list.");
        } else {
            System.out.println("No student found with that name.");
        }
    }
}