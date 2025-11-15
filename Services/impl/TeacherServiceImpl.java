package Services.impl;

import Library.Books;
import Services.TeacherService;

import static Services.impl.LibrarianServiceImpl2.booksList;

public class TeacherServiceImpl implements TeacherService {
    @Override
    public void requestBook(String name, String title, String author) {
        for(Books book : booksList){
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)){
                System.out.println("Teacher " + name + " requested for " + book.getTitle());
                return;
            }
        }
        System.out.println("Book NOT found!");
    }
}
