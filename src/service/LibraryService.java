package service;

import model.Book;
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
}
