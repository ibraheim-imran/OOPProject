package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;

import java.time.LocalDate;

public class DeleteBook implements Command{

	private final int bookId;
	
	public DeleteBook(int bookId) {
		this.bookId = bookId;
	}
	
	@Override
	public boolean modifiesData() {
		return true;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		
		Book book = library.getBookByID(bookId);
		
		if (book.isDeleted()) {
			throw new LibraryException("This book has already been deleted.");
		}
		
		if (book.isOnLoan()) {
			throw new LibraryException("Cannot delete a book that is currently on loan.");
		}
		
		book.setDeleted(true);
	}
}

