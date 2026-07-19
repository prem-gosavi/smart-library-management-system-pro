package main;

import java.util.Scanner;
import model.Book;
import model.Student;
import service.LibraryService;
import utils.InputHelper;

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
            System.out.println("5. Display Issued Books");
            System.out.println("6. Reports");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                // Book Management ****
                case 1:

                    int bookChoice;

                    do {
                        System.out.println("\n========== BOOK MANAGEMENT ==========");
                        System.out.println("1. Add Book");
                        System.out.println("2. Display Books");
                        System.out.println("3. Search Book");
                        System.out.println("4. Update Book");
                        System.out.println("5. Delete Book");
                        System.out.println("6. Display Books (Sorted)");
                        System.out.println("7. Search Book By Name");
                        System.out.println("0. Back");

                        bookChoice = InputHelper.readInt(sc, "Enter Choice : ");

                        switch (bookChoice) {

                            case 1:
                                int bookId = InputHelper.readInt(sc, "Enter Book ID: ");

                                System.out.print("Enter Book Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Author: ");
                                String author = sc.nextLine();

                                System.out.print("Enter Category: ");
                                String category = sc.nextLine();

                                System.out.print("Enter ISBN: ");
                                String isbn = sc.nextLine();

                                Book book = new Book(bookId, name, author, category, isbn);

                                libraryService.addBook(book);
                                break;

                            case 2:
                                libraryService.displayAllBooks();
                                break;

                            case 3:
                                int searchId = InputHelper.readInt(sc, "Enter Book ID : ");
                                libraryService.searchBook(searchId);
                                break;

                            case 4:
                                int updateId = InputHelper.readInt(sc, "Enter Book ID : ");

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
                                int deleteId = InputHelper.readInt(sc, "Enter Book ID : ");
                                libraryService.deleteBook(deleteId);
                                break;

                            case 6:
                                libraryService.displayBooksSorted();
                                break;

                            case 7:
                                sc.nextLine();
                                System.out.println("Enter Book Name Prefix: ");
                                String prefix = sc.nextLine();

                                libraryService.searchBooksByPrefix(prefix);
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid Choice!");

                        }

                    } while (bookChoice != 0);

                    break;

                // Student Management ****
                case 2:
                    int studentChoice;

                    do {
                        System.out.println("\n========== STUDENT MANAGEMENT ==========");
                        System.out.println("1. Add Student");
                        System.out.println("2. Display Students");
                        System.out.println("3. Search Student");
                        System.out.println("4. Update Student");
                        System.out.println("5. Delete Student");
                        System.out.println("6. Students With Books");
                        System.out.println("7. Students Without Books");
                        System.out.println("8. Count Students");
                        System.out.println("0. Back");

                        studentChoice = InputHelper.readInt(sc, "Enter Choice : ");

                        switch (studentChoice) {

                            case 1:
                                int studentId = InputHelper.readInt(sc, "Enter Student ID: ");

                                System.out.print("Enter Student Name: ");
                                String studentName = sc.nextLine();

                                System.out.print("Enter Email: ");
                                String email = sc.nextLine();

                                System.out.print("Enter Phone Number: ");
                                String phone = sc.nextLine();

                                System.out.print("Enter Course: ");
                                String course = sc.nextLine();

                                int semester = InputHelper.readInt(sc, "Enter Semester: ");

                                Student student = new Student(studentId, studentName, email, phone, course, semester,
                                        0);
                                libraryService.addStudent(student);
                                break;

                            case 2:
                                libraryService.displayAllStudents();
                                break;

                            case 3:
                                int searchStudent = InputHelper.readInt(sc, "Enter Student ID: ");
                                libraryService.searchStudent(searchStudent);
                                break;

                            case 4:
                                int updateStudentId = InputHelper.readInt(sc, "Enter Student ID : ");

                                System.out.print("Enter New Name: ");
                                String newName = sc.nextLine();

                                System.out.print("Enter New Email: ");
                                String newEmail = sc.nextLine();

                                System.out.print("Enter New Phone: ");
                                String newPhone = sc.nextLine();

                                System.out.print("Enter New Course: ");
                                String newCourse = sc.nextLine();

                                int newSemester = InputHelper.readInt(sc, "Enter New Semester: ");

                                libraryService.updateStudent(
                                        updateStudentId,
                                        newName,
                                        newEmail,
                                        newPhone,
                                        newCourse,
                                        newSemester);
                                break;

                            case 5:
                                int deleteStudent = InputHelper.readInt(sc, "Enter Student ID: ");

                                libraryService.deleteStudent(deleteStudent);
                                break;

                            case 6:
                                libraryService.displayStudentsWithBooks();
                                break;

                            case 7:
                                libraryService.displayStudentsWithoutBooks();
                                break;

                            case 8:
                                libraryService.countStudents();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    } while (studentChoice != 0);
                    break;

                // Issue Book ****
                case 3:
                    int issueBookId = InputHelper.readInt(sc, "Enter Book ID: ");
                    int issueStudentId = InputHelper.readInt(sc, "Enter Student ID: ");
                    libraryService.issueBook(issueBookId, issueStudentId);
                    break;

                // Return Book ***
                case 4:
                    int returnBookId = InputHelper.readInt(sc, "Enter Book ID: ");
                    libraryService.returnBook(returnBookId);
                    break;

                case 5:
                    libraryService.displayIssuedBooks();

                    break;

                // Report ****
                case 6:

                    int reportChoice;

                    do {

                        System.out.println("\n========== REPORTS ==========");
                        System.out.println("1. Total Books");
                        System.out.println("2. Total Students");
                        System.out.println("3. Total Issued Books");
                        System.out.println("4. Students With Books");
                        System.out.println("5. Students Without Books");
                        System.out.println("0. Back");

                        reportChoice = InputHelper.readInt(sc, "Enter Choice : ");

                        switch (reportChoice) {

                            case 1:
                                libraryService.countBooks();
                                break;

                            case 2:
                                libraryService.countStudents();
                                break;

                            case 3:
                                libraryService.displayIssuedBooks();
                                break;

                            case 4:
                                libraryService.displayStudentsWithBooks();
                                break;

                            case 5:
                                libraryService.displayStudentsWithoutBooks();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid Choice!");

                        }

                    } while (reportChoice != 0);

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
