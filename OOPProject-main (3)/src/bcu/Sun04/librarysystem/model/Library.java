package bcu.Sun04.librarysystem.model;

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
    
    
    public void deleteBook(int id) throws LibraryException{   //7.4 - fizzah (21 december)
    		Book book = getBookByID(id);
    		
    		if (book.isDeleted()) {
    			throw new LibraryException("The book has aready been delted.");
    		}
    		
    		if (book.isOnLoan()) {
    			throw new LibraryException("you cannot delete this book its on loan.");
    		}
    		
    		book.setDeleted(true);
    }
    
    public void deletePatron(int id) throws LibraryException{    //7.4 fizzah (21 december)
    		Patron patron = getPatronByID(id);
    		
    		if (!patron.getBooks().isEmpty()) {
    			throw new LibraryException(
    					"You cannot delete a patron who currently has borrowed a book");
    		}
    		patrons.remove(id);
    }
}
 