package bcu.Sun04.librarysystem.commands; //added by ibraheim 27th nov for 4.7

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;

import java.time.LocalDate;


public class RenewBook implements Command{

	private final int patronID;
	private final int bookID;
	
	public RenewBook(int patronID, int bookID) {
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
		patron.renewBook(book, dueDate);
		
		System.out.println("Book: " + bookID + " renewed for Patron- " + patronID);
				
		
;	}
}
