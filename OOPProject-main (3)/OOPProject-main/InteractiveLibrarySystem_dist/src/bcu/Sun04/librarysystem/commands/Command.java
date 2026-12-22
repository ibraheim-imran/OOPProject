package bcu.Sun04.librarysystem.commands;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;

import java.time.LocalDate;

public interface Command {

    public static final String HELP_MESSAGE = "Commands:\n"
            + "\tlistbooks                       print all books*\n"
            + "\tlistpatrons                     print all patrons\n"
            + "\taddbook                         add a new book*\n"
            + "\taddpatron                       add a new patron\n"
            + "\tshowbook                        show book details\n"
            + "\tshowpatron                      show patron details\n"
            + "\tborrow                          borrow a book (Patron ID) (Book ID)\n"
            + "\trenew                           renew a book\n"
            + "\treturn                          return a book\n"
            + "\tloadgui                         loads the GUI version of the app*\n"
            + "\thelp                            prints this help message*\n"
            + "\texit                            exits the program*";
    
    
     default boolean modifiesData(){
    	return false;
    }

    
    public void execute(Library library, LocalDate currentDate) throws LibraryException;
    
}
 