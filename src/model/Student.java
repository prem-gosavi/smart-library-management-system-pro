package model;

public class Student {

   // Attributes

    private int studentId;
    private String studentName;
    private String email;
    private String phoneNumber;
    private String course;
    private int semester;
    private int booksIssued;

    // Constructors
  
    public Student() {

    }

    public Student(int studentId,
                   String studentName,
                   String email,
                   String phoneNumber,
                   String course,
                   int semester,
                   int booksIssued) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.semester = semester;
        this.booksIssued = booksIssued;
    }

}