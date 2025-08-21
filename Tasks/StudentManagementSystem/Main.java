
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n📚 Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Edit Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    scanner.nextLine();
                    String name = scanner.nextLine();
                    System.out.print("Enter Roll No: ");
                    int roll = scanner.nextInt();
                    System.out.print("Enter Grade: ");
                    scanner.nextLine();
                    String grade = scanner.nextLine();
                    sms.addStudent(new Student(name, roll, grade));
                    break;

                case 2:
                    System.out.print("Enter Roll No to remove: ");
                    sms.removeStudent(scanner.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Roll No to edit: ");
                    int rno = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("New Grade: ");
                    String newGrade = scanner.nextLine();
                    sms.editStudent(rno, newName, newGrade);
                    break;

                case 4:
                    System.out.print("Enter Roll No to search: ");
                    Student s = sms.searchStudent(scanner.nextInt());
                    if (s != null) System.out.println("Found: " + s);
                    else System.out.println("❌ Student not found.");
                    break;

                case 5:
                    sms.displayAllStudents();
                    break;

                case 6:
                    sms.saveStudents();
                    System.out.println("📦 Data saved. Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        } while (choice != 6);

        scanner.close();
    }
}
