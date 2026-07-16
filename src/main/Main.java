package main;

import java.util.Scanner;

import model.Book;
import service.LibraryService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryService libraryService = new LibraryService();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println(" SMART LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Book Management");
            System.out.println("2. Student Management");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Reports");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    int bookChoice;

                    do {

                        System.out.println("\n========== BOOK MANAGEMENT ==========");
                        System.out.println("1. Add Book");
                        System.out.println("2. Display Books");
                        System.out.println("3. Search Book");
                        System.out.println("4. Update Book");
                        System.out.println("5. Delete Book");
                        System.out.println("0. Back");

                        System.out.print("Enter Choice : ");

                        bookChoice = sc.nextInt();

                        switch (bookChoice) {

                            case 1:
                                System.out.print("Enter Book ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter Book Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Author: ");
                                String author = sc.nextLine();

                                System.out.print("Enter Category: ");
                                String category = sc.nextLine();

                                System.out.print("Enter ISBN: ");
                                String isbn = sc.nextLine();

                                Book book = new Book(id, name, author, category, isbn);

                                libraryService.addBook(book);
                                break;

                            case 2:
                                libraryService.displayAllBooks();
                                break;

                            case 3:

                                System.out.print("Enter Book ID to Search: ");
                                int searchId = sc.nextInt();

                                libraryService.searchBook(searchId);

                                break;

                            case 4:

                                System.out.print("Enter Book ID: ");
                                int updateId = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter New Book Name: ");
                                String newName = sc.nextLine();

                                System.out.print("Enter New Author: ");
                                String newAuthor = sc.nextLine();

                                System.out.print("Enter New Category: ");
                                String newCategory = sc.nextLine();

                                System.out.print("Enter New ISBN: ");
                                String newIsbn = sc.nextLine();

                                libraryService.updateBook(updateId, newName, newAuthor, newCategory, newIsbn);

                                break;

                            case 5:

                                System.out.print("Enter Book ID to Delete: ");
                                int deleteId = sc.nextInt();

                                libraryService.deleteBook(deleteId);

                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid Choice!");

                        }

                    } while (bookChoice != 0);

                    break;

                case 2:
                    System.out.println("Student Management Selected");
                    break;

                case 3:
                    System.out.println("Issue Book Selected");
                    break;

                case 4:
                    System.out.println("Return Book Selected");
                    break;

                case 5:
                    System.out.println("Reports Selected");
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
