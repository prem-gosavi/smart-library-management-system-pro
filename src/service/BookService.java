package service;

import java.util.*;
import model.Book;
import trie.Trie;
import java.util.ArrayList;

public class BookService {
    private ArrayList<Book> books;
    private HashMap<Integer, Book> bookMap;
    private TreeMap<Integer, Book> bookTree;
    private Trie bookTrie;

    public BookService() {
        books = new ArrayList<>();
        bookMap = new HashMap<>();
        bookTree = new TreeMap<>();
        bookTrie = new Trie();
    }

    // Add Book with HashMap and ArrayList
    public void addBook(Book book) {
        books.add(book);
        // book ArrayList and HashMap both use
        bookMap.put(book.getBookId(), book);
        // Add Book use BST
        bookTree.put(book.getBookId(), book);
        // Add Book use Trie
        bookTrie.insert(book.getBookName());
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

    // Display All Books in sorted order using BST
    public void displayBooksSorted() {
        if (bookTree.isEmpty()) {
            System.out.println("No Books Availabel..");
            return;
        }

        System.out.println("\n===== BOOKS (SORTED BY ID) =====");

        for (Book book : bookTree.values()) {
            System.out.println(book);
        }
        System.out.println("===============================\n");
    }

    // Search Book By ID
    public Book searchBookById(int bookId) {
        // Search With HashMap and time co.. = O(1)
        return bookMap.get(bookId);
    }

    // Delte Book By ID
    public void deleteBookById(int bookId) {
        Book book = searchBookById(bookId);

        if (book != null) {
            books.remove(book);
            bookMap.remove(bookId);
            // Delete Book with BST
            bookTree.remove(bookId);
            System.out.println("Book Deleted Successfully...");
        } else {
            System.out.println("Book Not Found..");
        }
    }

    // Search BooksByPrefix using Trie
    public void searchByPrefix(String prefix) {
        System.out.println("\n===== SEARCH RESULT =====");
        ArrayList<String> books = bookTrie.searchByPrefix(prefix);
        if (books.isEmpty()) {
            System.out.println("No Books Found!");
            return;
        }
        for (String book : books) {
            System.out.println(book);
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
