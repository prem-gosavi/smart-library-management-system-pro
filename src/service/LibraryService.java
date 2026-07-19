package service;

import model.Book;
import model.IssueRecord;
import model.Student;

public class LibraryService {
    private BookService bookService;
    private StudentService studentService;
    private IssueService issueService;

    public LibraryService() {

        bookService = new BookService();
        studentService = new StudentService();
        issueService = new IssueService();

    }

    // display all Students
    public void displayAllStudents() {
        studentService.displayAllStudents();
    }

    public void searchStudent(int studentId) {

        Student student = studentService.searchStudentById(studentId);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student Not Found!");
        }

    }

    public void updateStudent(int studentId,
            String name,
            String email,
            String phone,
            String course,
            int semester) {

        studentService.updateStudent(
                studentId,
                name,
                email,
                phone,
                course,
                semester);

    }

    public void deleteStudent(int studentId) {

        studentService.deleteStudentById(studentId);

    }

    public void displayStudentsWithBooks() {

        studentService.displayStudentsWithBooks();

    }

    public void displayStudentsWithoutBooks() {

        studentService.displayStudentsWithoutBooks();

    }

    public void countStudents() {

        studentService.countStudents();

    }

    // display all Books
    public void displayAllBooks() {
        bookService.displayAllBooks();
    }

    public void searchBook(int bookId) {

        Book book = bookService.searchBookById(bookId);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book Not Found!");
        }

    }

    // Search BooksByPrefix using Trie
    public void searchBooksByPrefix(String prefix) {
        bookService.searchByPrefix(prefix);
    }

    // Display All Books in sorted order using BST
    public void displayBooksSorted() {
        bookService.displayBooksSorted();
    }

    public void updateBook(int id,
            String name,
            String author,
            String category,
            String isbn) {

        bookService.updateBook(id, name, author, category, isbn);

    }

    public void deleteBook(int id) {

        bookService.deleteBookById(id);

    }

    public void addBook(Book book) {
        bookService.addBook(book);
    }

    public void addStudent(Student student) {
        studentService.addStudent(student);
    }

    // issue Book
    public void issueBook(int bookId, int studentId) {

        Book book = bookService.searchBookById(bookId);
        Student student = studentService.searchStudentById(studentId);

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        if (student == null) {
            System.out.println("Student Not Found!");
            return;
        }

        IssueRecord alreadyIssued = issueService.searchIssueByBookId(bookId);

        if (alreadyIssued != null && !alreadyIssued.isReturned()) {
            System.out.println("Book is already issued!");
            return;
        }

        IssueRecord issue = new IssueRecord(
                issueService.getNextIssueId(),
                book,
                student,
                null,
                null,
                null,
                false,
                0);

        issueService.issueBook(issue);

    }

    public void returnBook(int bookId) {

        issueService.returnBook(bookId);

    }

    public void displayIssuedBooks() {
        issueService.displayAllIssuedBooks();
    }

    public void countBooks() {
        bookService.countBooks();
    }

}
