//package Services.impl;
//
//import Library.BasicUser;
//import Library.Books;
//import Library.Teacher;
//import Services.LibrarianService;
//
//import static Services.impl.LibrarianServiceImpl2.teacherList;
//import static Services.impl.LibrarianServiceImpl2.studentList;
//import static Services.impl.LibrarianServiceImpl2.booksList;
//
//public class LibrarianServiceImpl implements LibrarianService {
//
//    @Override
//    public void giveBooks(String name, BasicUser level, String title, String author) {
//        if(level instanceof Teacher){
//            System.out.println(level.getUserName() + "borrowed " + title);
//            for(Books books : booksList){
//                booksList.remove(books);
//            }
//        }
//    }
//
//    @Override
//    public void loadBooks() {
//
//    }
//
//    @Override
//    public void loadStudent() {
//
//    }
//
//    @Override
//    public void loadTeachers() {
//
//    }
//}
