package service;

import java.util.ArrayList;

import model.Book;
import model.Student;

public class StudentService {
    private ArrayList<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");

    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Avilable..");
            return;
        }

        System.out.println("\n========== STUDENT LIST ==========");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("==================================\n");
    }

    public Student searchStudentById(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public void deleteStudentById(int studentId) {
        Student student = searchStudentById(studentId);

        if (student != null) {
            students.remove(student);
            System.out.println("Student Delete Successfully..");
        } else {
            System.out.println("Student Not Found..");
        }
    }

    public void updateStudent(int studentId,
            String newName,
            String newEmail,
            String newPhone,
            String newCourse,
            int newSemester) {

        Student student = searchStudentById(studentId);

        if (student != null) {
            System.out.println("\n========== STUDENT BEFORE UPDATE ==========");
            System.out.println(student);

            student.setStudentName(newName);
            student.setEmail(newEmail);
            student.setPhoneNumber(newPhone);
            student.setCourse(newCourse);
            student.setSemester(newSemester);

            System.out.println("\nStudent Updated Successfully!");

            System.out.println("\n========== STUDENT AFTER UPDATE ==========");
            System.out.println(student);
        } else {
            System.out.println("Student Not Found");
        }
    }

    public void displayStudentsWithBooks() {
        System.out.println("\n===== STUDENTS WITH BOOKS =====");
        for (Student student : students) {
            if (student.getBooksIssued() > 0) {
                System.out.println(student);
            }
        }
    }

    public void displayStudentsWithoutBooks() {
        System.out.println("\n===== STUDENTS WITHOUT BOOKS =====");
        for (Student student : students) {
            if (student.getBooksIssued() == 0) {
                System.out.println(student);
            }
        }
    }

    public void countStudents() {
        System.out.println("Total Students :" + students.size());
    }

}
