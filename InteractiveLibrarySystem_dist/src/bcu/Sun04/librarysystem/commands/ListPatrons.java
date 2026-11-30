package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Patron;
import java.time.LocalDate; //this was added by an LLM when checking code as AddBook.java & AddPatron.java use the same method structure

public class ListPatrons implements Command{

	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		
		for (Patron patron : library.getPatrons()) {
			System.out.println(patron.getDetailsShort());
		}
	}
}
