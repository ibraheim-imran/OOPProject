package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;

import java.time.LocalDate;

public class DeletePatron implements Command{

	private final int patronId;
	
	public DeletePatron(int patronId) {
		this.patronId = patronId;
		
	}
	
	@Override
	public boolean modifiesData() {
		return true;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		
		Patron patron = library.getPatronByID(patronId);
		
		if (patron.isDeleted()) {
			throw new LibraryException("Cannot delete a patron who has books on loan.");
		}
		
		patron.setDeleted(true);
	}
}
