package Services.impl;

import Library.Teacher;
import Services.LibrarianService;
import Services.TeacherService;

import java.util.Optional;

import static Services.impl.LibrarianServiceImpl2.teacherList;

public class TeacherServiceImpl implements TeacherService {
    LibrarianService librarian = new LibrarianServiceImpl2();

    @Override
    public void requestBook(String name, String title, String author) {
        Optional<Teacher> teacher = teacherList
                .stream()
                .filter(s-> s.getUserName().equalsIgnoreCase(name))
                .findFirst();

        if(teacher.isPresent()){
            Teacher teacherFound = teacher.get();
            librarian.giveBooks(teacherFound.getUserName(), teacherFound.getLevel(), title, author);
        } else {
            System.out.println("Teacher with name " + name + " NOT found.");
        }
    }
}
