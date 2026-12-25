package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;

import java.time.LocalDate;

public class DeletePatron implements Command{

	private final int patronId;
	
	/**
	 * Creates a delete patron command for a specified patron
	 * 
	 * @param patronId the ID of the patron that needs deleting 
	 */
	
	public DeletePatron(int patronId) {
		this.patronId = patronId;
		
	}
	
	/**
	 * Checks whether this command modifies the library data
	 * 
	 * @return true because deleting a patron modifies librarry data
	 */
	
	@Override
	public boolean modifiesData() {
		return true;
	}
	
	/**
	 * Executed the soft deletion of the specified patron.
	 * The patron cannot be deleted if they have books on loan
	 * 
	 * @param library the library containing the patron
	 * @param currentDate the current date
	 * @throws LibraryException if the patron does not exist, is already deleted or has books on a loan
	 */
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		
		Patron patron = library.getPatronByID(patronId);
		
		if (patron.isDeleted()) {
			throw new LibraryException("Cannot delete a patron who has books on loan.");
		}
		
		patron.setDeleted(true);
	}
}
