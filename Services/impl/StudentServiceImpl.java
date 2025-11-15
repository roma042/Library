package Services.impl;

import Library.Student;
import Services.LibrarianService;
import Services.StudentService;

import java.util.Optional;

import static Services.impl.LibrarianServiceImpl2.studentList;

public class StudentServiceImpl implements StudentService {
    LibrarianService librarian = new LibrarianServiceImpl2();


    @Override
    public void requestBook(String name, String title, String author) {
        Optional<Student> student = studentList
                .stream()
                .filter(s-> s.getUserName().equalsIgnoreCase(name))
                .findFirst();

        if(student.isPresent()){
            Student studentFound = student.get();
            librarian.giveBooks(studentFound.getUserName(), studentFound.getStudentLevel(), title, author);
        } else {
            System.out.println("Student with name " + name + " NOT found.");
        }
    }
}
