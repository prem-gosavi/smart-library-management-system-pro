package model;

public class Book {

  
    // Attributes
    
    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private String isbn;

    // Constructors
    public Book() {

    }

    public Book(int bookId, String bookName, String author,
                String category, String isbn) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
    }

    // Getters & Setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    // toString()
    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", bookName='" + bookName + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", isbn='" + isbn + '\'' +
                '}';
    }
}