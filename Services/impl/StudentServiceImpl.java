package Services.impl;

import Library.Books;
import Services.StudentService;
import static Services.impl.LibrarianServiceImpl2.booksList;

public class StudentServiceImpl implements StudentService {
    @Override
    public void requestBook(String name, String title, String author) {
        for(Books book : booksList){
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)){
                System.out.println(name + " requested for " + book.getTitle());
                return;
            }
        }
        System.out.println("Books NOT found!");
    }
}
