import Services.LibrarianService;
import Services.StudentService;
import Services.TeacherService;
import Services.impl.LibrarianServiceImpl2;
import Services.impl.StudentServiceImpl;
import Services.impl.TeacherServiceImpl;

public class Main {
    public static void main(String[] args) {

        LibrarianService library = new LibrarianServiceImpl2();

        library.loadStudent();
        library.loadBooks();
        library.loadTeachers();
        library.giveBooks("Richard", "junior", "purple hibiscus", "Chimamanda");
        library.giveBooks("Izuu", "junior", "Hydrology", "Chiedozie Nnaji");
        library.giveBooks("Kate", "Senior", "purple hibiscus", "Chimamanda");
        library.giveBooks("Modesta", "teacher", "Things Fall Apart", "Chinua Achebe");

        StudentService student = new StudentServiceImpl();
        student.requestBook("Gideon","Hydrology","Chiedozie Nnaji");

        TeacherService teacher = new TeacherServiceImpl();
        teacher.requestBook("Okwara", "Strength of Material", "Oguaghamba Jidenna");
    }
}
