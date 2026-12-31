package lms;

import lms.service.Library;
import lms.ui.MainFrame;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Student;
import lms.model.Staff;

import javax.swing.SwingUtilities;

public class GuiMain {
    public static void main(String[] args){
        Library library = new Library();

        Book book1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book book2 = new Book("B002", "Effective Java", "Joshua Bloch");
        DVD dvd1 = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine magazine1 = new Magazine("M001", "Software Weekly", 42);

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(dvd1);
        library.addItem(magazine1);


        Student student = new Student("S001", "Nadeesha Perera");
        Staff staff = new Staff("ST001", "Mr. Kasun Silva");

        library.addMember(student);
        library.addMember(staff);

        SwingUtilities.invokeLater(()->{
            MainFrame frame = new MainFrame(library);
            frame.setVisible(true);
        });
    }
}
