
package bcu.Sun04.librarysystem.model;

import java.time.LocalDate;
import java.util.*;

import bcu.Sun04.librarysystem.main.LibraryException;

public class Library {
    
    private final int loanPeriod = 7;
    private final Map<Integer, Patron> patrons = new TreeMap<>();
    private final Map<Integer, Book> books = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }
    
    public List<Patron> getPatrons() { //4.4 ibraheim 25th nov
    	List<Patron> out = new ArrayList<>(patrons.values());
    	return Collections.unmodifiableList(out);
    }
    

    public Book getBookByID(int id) throws LibraryException {
        if (!books.containsKey(id)) {
            throw new LibraryException("There is no such book with that ID.");
        }
        return books.get(id);
    }

    public Patron getPatronByID(int id) throws LibraryException {
        // TODO: implementation here - ibraheim completed this 25th Nov
    	if (!patrons.containsKey(id)) {
    		throw new LibraryException("There is no patron with that ID.");
    	}
        return patrons.get(id);
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    public void addPatron(Patron patron) {
        // TODO: implementation here
    	if (patrons.containsKey(patron.getId())) {
    		throw new IllegalArgumentException("Duplicate patron ID.");
    		
    	}
    	patrons.put(patron.getId(), patron);
    }
    /**
     * Soft deletes a book by marking it as deleted and removing it visibly instead of removing it from the library
     * 
     * A book can not be deleted if it is currently on loan
     * @param id the ID of the book to delete
     * @throws LibraryException if the book does not exist, is already deleted or is currently on loan
     */
    
    
    
    public void deleteBook(int id) throws LibraryException{   //7.1 - ibraheim 20th dec - review - fizzah (21 december)
    		Book book = getBookByID(id);
    		
    		if (book.isDeleted()) {
    			throw new LibraryException("The book has aready been deleted.");
    		}
    		
    		if (book.isOnLoan()) {
    			throw new LibraryException("you cannot delete this book its on loan.");
    		}
    		
    		book.setDeleted(true);
    }
    
    /**
     * Soft deletes a patron from the library by marking them as deleted and hiding it when viewing it in GUI
     * A patron cannot be deleted if they have books on loan
     * 
     * @param id the ID of the patron to delete
     * @throws LibraryException if the patron doesnt exist, is already deleted or has books on loan
     */
    
    
    public void deletePatron(int id) throws LibraryException{    //7.2 - ibraheim 20th dec - review fizzah (21 december)
    		Patron patron = getPatronByID(id);
    		
    		if (patron.isDeleted()) {
    			throw new LibraryException("The book as already been deleted");
    		}
    		
    		if (!patron.getBooks().isEmpty()) {
    			throw new LibraryException("You cannot delete a patron who currently has borrowed a book");
    		}
    		patron.setDeleted(true);
    }
    
    
    public void issueBook(int bookId, int patronId) throws LibraryException{    // 8.2 fizzah 28 december) 
    	
    	Book book = getBookByID(bookId);
    	Patron patron = getPatronByID(patronId);
    	
    	if (book.isDeleted()) {
    		throw new LibraryException("This book has been deleted");
    	}
    	
    	if (patron.isDeleted()) {
    		throw new LibraryException("This patron has been deleted");
    	}
    	
    	LocalDate dueDate = LocalDate.now().plusDays(loanPeriod);
    	patron.borrowBook(book, dueDate);
    	
    	
    }
    
    
    
    
}
 