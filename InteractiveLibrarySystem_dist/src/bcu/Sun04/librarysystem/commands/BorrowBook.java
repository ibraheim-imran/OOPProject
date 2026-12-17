package bcu.Sun04.librarysystem.commands;

import java.time.LocalDate;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;

public class BorrowBook implements Command {

	private final int patronID;
	private final int bookID;
	
	public BorrowBook(int patronID, int bookID) {
		this.patronID = patronID;
		this.bookID = bookID;
	}
	
	 @Override
	    public boolean modifiesData(){
	    	return true;
	    }
	
	@Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {

        Patron patron = library.getPatronByID(patronID);
        Book book = library.getBookByID(bookID);

        LocalDate dueDate = currentDate.plusDays(library.getLoanPeriod());

        patron.borrowBook(book, dueDate);

        System.out.println("Book #" + bookID + " borrowed by Patron #" + patronID);
    }
}
