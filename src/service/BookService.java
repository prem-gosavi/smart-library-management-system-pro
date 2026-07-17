package service;

import java.util.*;
import model.Book;

public class BookService {
    private ArrayList<Book> books;

    public BookService() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully..");
    }

    // Display All Books
    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available..");
            return;
        }

        System.out.println("\n========== BOOK LIST ==========");

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println("===============================\n");
    }

    // Search Book By ID
    public Book searchBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    // Delte Book By ID
    public void deleteBookById(int bookId) {
        Book book = searchBookById(bookId);

        if (book != null) {
            books.remove(book);
            System.out.println("Book Deleted Successfully...");
        } else {
            System.out.println("Book Not Found..");
        }
    }

    // Update
    public void updateBook(int bookId, String newBookName, String newAuthor, String newCategory, String newIsbn) {
        Book book = searchBookById(bookId);

        if (book != null) {
            System.out.println("\n========== BOOK BEFORE UPDATE ==========");
            System.out.println(book);

            book.setBookName(newBookName);
            book.setAuthor(newAuthor);
            book.setCategory(newCategory);
            book.setIsbn(newIsbn);

            System.out.println("\nBook Updated Successfully!");

            System.out.println("\n========== BOOK AFTER UPDATE ==========");
            System.out.println(book);
        } else {
            System.out.println("Book Not Found..");
        }
    }

    // Count
    public void countBooks() {

        System.out.println("Total Books : " + books.size());

    }

}
