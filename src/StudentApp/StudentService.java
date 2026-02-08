package StudentApp;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public boolean isRollNoExists(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return true;
            }
        }
        return false;
    }

    public void addStudent(Student student) {
        if (isRollNoExists(student.getRollNo())) {
            System.out.println("Student with this roll number already exists.");
            return;
        }
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                students.remove(s);
                System.out.println("Student deleted successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void updateStudent(int rollNo, String newName, String newCourse) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                s.setName(newName);
                s.setCourse(newCourse);
                System.out.println("Student details updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
