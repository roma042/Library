package Services;

import Library.BasicUser;

public interface LibrarianService {
    void giveBooks(String name, String level, String title, String author);
    void loadBooks();
    void loadStudent();
    void loadTeachers();

}
