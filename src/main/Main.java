package main;

import model.Book;
import model.Student;
import service.BookService;
import service.StudentService;

public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService();
       Book book1 = new Book(101,
                "Java Programming",
                "James Gosling",
                "Programming",
                "9781234567890");
               bookService.addBook(book1);
               bookService.displayAllBook();

            //    Book foundBook = bookService.searchBookById(101);
            //     if(foundBook != null){
            //         System.out.println(foundBook    );
            //     }else{
            //         System.out.println("Book Not Found");
            //     }

        //     bookService.deletBookById(101);
        //    bookService.displayAllBook();
             
          bookService.updateBook(
        101,
        "Java Programming Complete Guide",
        "James bond",
        "Programming",
        "97899999000000"
);


            StudentService studentService = new StudentService();
            Student student1 = new Student(
        1,
        "Prem Gosavi",
        "prem@gmail.com",
        "9876543210",
        "BCA",
        5,
        2
);

Student student2 = new Student(
        2,
        "Rahul Patel",
        "rahul@gmail.com",
        "9876500000",
        "BCA",
        5,
        0
);

    studentService.addStudent(student1);
studentService.addStudent(student2);

studentService.displayAllStudents();

studentService.searchStudentById(1);

studentService.displayStudentsWithBooks();

studentService.displayStudentsWithoutBooks();

studentService.countStudents();
    }
}
