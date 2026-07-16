package model;

public class IssueRecord {

    // Attributes

    private int issueId;
    private Book book;
    private Student student;
    private String issueDate;
    private String dueDate;
    private String returnDate;
    private boolean returned;

    public IssueRecord() {

    }

    public IssueRecord(int issueId,
            Book book,
            Student student,
            String issueDate,
            String dueDate,
            String returnDate,
            boolean returned) {

        this.issueId = issueId;
        this.book = book;
        this.student = student;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }

    // Getters & Setters
    public int getIssueId() {
        return issueId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    @Override
    public String toString() {
        return "IssueRecord{" +
                "issueId=" + issueId +
                ", book=" + book +
                ", student=" + student +
                ", issueDate='" + issueDate + '\'' +
                ", dueDate='" + dueDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", returned=" + returned +
                '}';
    }

}
