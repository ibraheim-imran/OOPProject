package bcu.Sun04.librarysystem.commands;
import bcu.Sun04.librarysystem.model.Patron;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;

import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;
    private final String email;  // 5.2 - fizzah 03 december (update and make changes)

    public AddPatron(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    
    @Override
    public boolean modifiesData(){
    	return true;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here- 4.1 ibraheim 25th nov
    	int maxId = 0;
    	
    	if (library.getPatrons().size() > 0) {
    		int lastIndex = library.getPatrons().size() - 1;
    		maxId = library.getPatrons().get(lastIndex).getId();
    		
    	}
    	Patron patron = new Patron(++maxId, name, phone, email);
    	
    	library.addPatron(patron);
    	
    }
}
 