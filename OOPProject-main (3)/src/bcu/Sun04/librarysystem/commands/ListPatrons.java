package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;

import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;
import java.time.LocalDate; //this was added by an LLM when checking code as AddBook.java & AddPatron.java use the same method structure
import java.util.List;

public class ListPatrons implements Command{

	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		
		List<Patron> patrons = library.getPatrons();
		int count = 0;
		
		for (Patron patron : patrons) {
			if (!patron.isDeleted()) {
				System.out.println(patron.getDetailsShort());
				count++;
			}
			
		}
		System.out.println(count + " patron(s)");
	}
}
