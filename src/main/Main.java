package main;

import model.Book;
import service.BookService;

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
    }
}
