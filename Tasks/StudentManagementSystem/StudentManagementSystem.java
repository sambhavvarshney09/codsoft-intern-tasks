
import java.util.*;
import java.io.*;

public class StudentManagementSystem {
    private List<Student> students;
    private final String filePath = "students.dat";

    public StudentManagementSystem() {
        students = loadStudents();
    }

    public void addStudent(Student student) {
        if (student.getName().isEmpty() || student.getGrade().isEmpty()) {
            System.out.println("Invalid input. Name and Grade can't be empty.");
            return;
        }
        students.add(student);
        System.out.println("Student added.");
    }

    public void removeStudent(int rollNumber) {
        boolean removed = students.removeIf(s -> s.getRollNumber() == rollNumber);
        System.out.println(removed ? "Student removed." : "Student not found.");
    }

    public void editStudent(int rollNumber, String newName, String newGrade) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                s.setName(newName);
                s.setGrade(newGrade);
                System.out.println("Student updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) return s;
        }
        return null;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public void saveStudents() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    private List<Student> loadStudents() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            return (List<Student>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
