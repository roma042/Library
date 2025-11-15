package Services.impl;

import Library.BasicUser;
import Library.Books;
import Library.Student;
import Library.Teacher;
import Services.LibrarianService;

import java.util.ArrayList;
import java.util.List;

public class LibrarianServiceImpl2 implements LibrarianService {
    public static List<Books> booksList = new ArrayList<>();
    public static List<Student> studentList = new ArrayList<>();
    public static List<Teacher> teacherList = new ArrayList<>();

    private void validation() {

    }

    @Override
    public void giveBooks(String name, String level, String title, String author) {
            boolean bookAssigned = false;
        for (Student student : studentList) {
            if (student.getUserName().equalsIgnoreCase(name) && student.getStudentLevel().equalsIgnoreCase(level)) {
                for (Books book : booksList) {
                    if (book.getTitle().equalsIgnoreCase(title) && (book.getAuthor().equalsIgnoreCase(author))) {
                        System.out.println(student.getUserName() + " take the book " + book.getTitle() + " by " + book.getAuthor());
                        booksList.remove(book);
                        System.out.println("Total number of books in library: " + booksList.size());
                        bookAssigned = true;
                        return;
                    }
                }
            }
        }
        for (Teacher teacher : teacherList) {
            if (teacher.getUserName().equalsIgnoreCase(name) && teacher.getLevel().equals(level)) {
                for (Books book : booksList) {
                    if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                        System.out.println(teacher.getUserName() + " take the book " + book.getTitle() + " by " + book.getAuthor());
                        booksList.remove(book);
                        System.out.println("Total number of books in library: " + booksList.size());
                        bookAssigned = true;
                        return;
                    }
                }
            }
        }

        System.out.println("Book taken!");
    }

    @Override
    public void loadBooks() {
        Books book1 = new Books();
        book1.setTitle("Things Fall Apart");
        book1.setAuthor("Chinua Achebe");
        book1.setBookId(1);

        Books book2 = new Books();
        book2.setTitle("Purple Hibiscus");
        book2.setAuthor("Chimamanda");
        book2.setBookId(2);

        Books book3 = new Books();
        book3.setTitle("Strength of Material");
        book3.setAuthor("Oguaghamba Jidenna");
        book3.setBookId(3);

        Books book4 = new Books();
        book4.setTitle("Hydrology");
        book4.setAuthor("Chiedozie Nnaji");
        book4.setBookId(4);

        Books book5 = new Books();
        book5.setTitle("Purple Hibiscus");
        book5.setAuthor("Chimamanda");
        book5.setBookId(5);

        booksList.add(book1);
        booksList.add(book2);
        booksList.add(book3);
        booksList.add(book4);
        booksList.add(book5);
//        System.out.println("Number of books in the library: " + booksList.size());
//        for (Books books : booksList) {
//            System.out.println("Title: " + books.getTitle() + " Author: " + books.getAuthor() + " Book ID: " + books.getBookId());
//        }
    }

    @Override
    public void loadStudent() {
        Student student1 = new Student();
        student1.setUserName("Richard");
        student1.setStudentLevel("junior");
        student1.setUserID(100);

        Student student2 = new Student();
        student2.setUserName("Kate");
        student2.setStudentLevel("senior");
        student2.setUserID(101);

        Student student3 = new Student();
        student3.setUserName("Gideon");
        student3.setStudentLevel("junior");
        student3.setUserID(102);

        Student student4 = new Student();
        student4.setUserName("Izuu");
        student4.setStudentLevel("junior");
        student4.setUserID(103);
        Student student5 = new Student();
        student5.setUserName("Nzube");
        student5.setStudentLevel("senior");
        student5.setUserID(104);

        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);
        studentList.add(student4);
        studentList.add(student5);
//        System.out.println("Number of students: " + studentList.size());
//        for (Student student : studentList) {
//            System.out.println("Name: " + student.getUserName() + " Level: " + student.getStudentLevel() + " ID: " + student.getUserID());
//        }
    }

    @Override
    public void loadTeachers() {
        Teacher teacher1 = new Teacher();
        teacher1.setUserName("Gloria");
        teacher1.setQualification("NCE");
        teacher1.setCourseTaught("Agric");
        teacher1.setGender("F");
        teacher1.setLevel("teacher");

        Teacher teacher2 = new Teacher();
        teacher2.setUserName("Modesta");
        teacher2.setQualification("B.Sc");
        teacher2.setCourseTaught("Business Studies");
        teacher2.setGender("F");
        teacher2.setLevel("teacher");

        Teacher teacher3 = new Teacher();
        teacher3.setUserName("Tochukwu");
        teacher3.setQualification("B.Sc");
        teacher3.setCourseTaught("Chemistry");
        teacher3.setGender("M");
        teacher3.setLevel("teacher");

        Teacher teacher4 = new Teacher();
        teacher4.setUserName("Onyedika");
        teacher4.setQualification("B.Sc");
        teacher4.setCourseTaught("Economics");
        teacher4.setGender("M");
        teacher4.setLevel("teacher");

        Teacher teacher5 = new Teacher();
        teacher5.setUserName("Okwara");
        teacher5.setQualification("NCE");
        teacher5.setCourseTaught("HPE");
        teacher5.setGender("F");
        teacher5.setLevel("teacher");

        teacherList.add(teacher1);
        teacherList.add(teacher2);
        teacherList.add(teacher3);
        teacherList.add(teacher4);
        teacherList.add(teacher5);
//        System.out.println("Number of teacher: " + teacherList.size());
    }
}
