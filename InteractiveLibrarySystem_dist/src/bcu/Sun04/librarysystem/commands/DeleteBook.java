package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;

import java.time.LocalDate;

public class DeleteBook implements Command{

	private final int bookId;
	
	/**
	 * Creates a delete book command for a specific book
	 * @param bookId the ID of the book to delete
	 */
	
	
	public DeleteBook(int bookId) {
		this.bookId = bookId;
	}
	
	
	/**
	 * Checks whether this command modifies the library data
	 * 
	 * @return true because deleting a book modifies library data
	 */
	
	@Override
	public boolean modifiesData() {
		return true;
	}
	
	/**
	 * Executes the soft deletion of a specified book
	 * The book can not be deleted if it is currently on loan
	 * 
	 * @param library the library containing the book
	 * @param currentDate the currentdate
	 * @throws LibraryException if the book doesnt exist, is already deleted or is currently on loan
	 */
	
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

