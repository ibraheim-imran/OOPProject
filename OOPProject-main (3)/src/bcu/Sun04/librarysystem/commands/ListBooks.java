package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;

import java.time.LocalDate;
import java.util.List;

public class ListBooks implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Book> books = library.getBooks();
        int count = 0;
        
        for (Book book : books) {
        	if (!book.isDeleted()) {
            System.out.println(book.getDetailsShort());
            count = count + 1;
        	}
        }
        System.out.println(count + " book(s)");
    }
}
 