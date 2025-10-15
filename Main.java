import Services.LibrarianService;
import Services.impl.LibrarianServiceImpl2;

public class Main {
    public static void main(String[] args) {
        LibrarianService library = new LibrarianServiceImpl2();

        library.loadStudent();
        library.loadBooks();
        library.loadTeachers();
        library.giveBooks("Gideon", "junior", "purple hibiscus", "Chimamanda");
        library.giveBooks("Izuu", "junior", "Hydrology", "Chiedozie Nnaji");
        library.giveBooks("Kate", "Senior", "purple hibiscus", "Chimamanda");
    }
}
