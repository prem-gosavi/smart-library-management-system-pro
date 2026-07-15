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

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }

    public int getBooksIssued() {
        return booksIssued;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setBooksIssued(int booksIssued) {
        this.booksIssued = booksIssued;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", studentName=" + studentName + ", email=" + email
                + ", phoneNumber=" + phoneNumber + ", course=" + course + ", semester=" + semester + ", booksIssued="
                + booksIssued + "]";
    }

}