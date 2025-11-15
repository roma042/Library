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


        StudentService student = new StudentServiceImpl();
        student.requestBook("Gideon","Hydrology","Chiedozie Nnaji");
        student.requestBook("Richard", "Hju=", "Chimamanda");
        student.requestBook("Izuu",  "Hydrology", "Chiedozie Nnaji");
        student.requestBook("Okay", "purple hibiscus", "Chimamanda");


        TeacherService teacher = new TeacherServiceImpl();
        teacher.requestBook("Okwara", "Strength of Material", "Oguaghamba Jidenna");
        teacher.requestBook("Modesta", "Things Fall Apart", "Chinua Achebe");
    }
}
