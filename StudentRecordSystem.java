import java.util.List;
import java.util.Scanner;

public class StudentRecordSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": viewAll(); break;
                case "3": viewById(); break;
                case "4": updateStudent(); break;
                case "5": deleteStudent(); break;
                case "6": sortMenu(); break;
                case "0":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Student Record Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Sort Students");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        double marks = readDouble("Enter marks (0-100): ");
        Student s = manager.addStudent(name, marks);
        System.out.println("Added: " + s);
    }

    private static void viewAll() {
        List<Student> all = manager.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        all.forEach(System.out::println);
    }

    private static void viewById() {
        int id = readInt("Enter ID: ");
        Student s = manager.findById(id);
        if (s == null) System.out.println("Student not found.");
        else System.out.println(s);
    }

    private static void updateStudent() {
        int id = readInt("Enter ID to update: ");
        Student s = manager.findById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Leave blank to keep current value.");
        System.out.print("New name (" + s.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New marks (" + s.getMarks() + "): ");
        String marksStr = scanner.nextLine().trim();

        Double marks = null;
        if (!marksStr.isEmpty()) {
            try {
                marks = Double.parseDouble(marksStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks. Update aborted.");
                return;
            }
        }
        boolean ok = manager.updateStudent(id, name.isEmpty() ? null : name, marks);
        System.out.println(ok ? "Updated: " + manager.findById(id) : "Update failed.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter ID to delete: ");
        boolean ok = manager.deleteStudent(id);
        System.out.println(ok ? "Deleted successfully." : "ID not found.");
    }

    private static void sortMenu() {
        System.out.println("Sort by: 1) ID  2) Name  3) Marks (desc)");
        String c = scanner.nextLine().trim();
        switch (c) {
            case "1": manager.sortById(); System.out.println("Sorted by ID."); break;
            case "2": manager.sortByName(); System.out.println("Sorted by name."); break;
            case "3": manager.sortByMarksDesc(); System.out.println("Sorted by marks (descending)."); break;
            default: System.out.println("Invalid choice.");
        }
    }

    // Utility input helpers
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String in = scanner.nextLine().trim();
            try { return Integer.parseInt(in); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String in = scanner.nextLine().trim();
            try { return Double.parseDouble(in); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }
}
