package bcu.Sun04.librarysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bcu.Sun04.librarysystem.main.LibraryException;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    //8.1 -ibraheim 25th dec -- This stores all loans belonging to a patron
    private final List<Loan> loanHistory = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();
    private String email;  // 5.2 - fizzah 03 december (add property and update constructor)
    private int maxBooks = 2;  // 7.3 - fizzah (21 december)
    
    
    private boolean deleted = false; //7.2 ibraheim 17 december
    
    // TODO: implement constructor here-4.1- ibraheim completed this 25th nov
    
    public Patron(int id, String name, String phone, String email) {
    	this.id = id;
    	this.name = name;
    	this.phone = phone;
    	this.email = email;
    	
    }
    
    public String getName() { 
    	return name;
    }
    
    public String getPhone() {
    	return phone;
    }
    
    public List<Book> getBooks() {
    	return new ArrayList<>(books);
    }
    
    public int getId() {
    	return id;
    }
    
    public String getEmail() {  // 5.2 - fizzah 03 december (add getter for email)
    		return email;
    }
    
    public String getDetailsShort() { //4.3 ibraheim 25th nov
    	return "Patron  " + id + " - " + name;
    }
    
    public String getDetailsLong() {
    	return "Patron  " + id + "\nName: " + name + "\nPhone: " + phone + "\nEmail: " + email;
    }
    
    public List<Loan> getLoanHistory() {
    	return new ArrayList<>(loanHistory);
    }
    
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here-4.5 ibraheim 25th nov
    	if (book.isOnLoan()) {
    		throw new LibraryException("this book is already on loan.");
    	}
    	LocalDate startDate = LocalDate.now();
    	
    	Loan loan = new Loan(this, book, startDate, dueDate);
    	
    	book.setLoan(loan);
    	loanHistory.add(loan);
    	addBook(book);
    }
    
    public void limitBooks() throws LibraryException{   // 7.3 // fizzah (21 december)
    		if (books.size() >= maxBooks) {
    			throw new LibraryException("Patron has reached the maximum limit. ");
    		}
    }

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here- 4.7 ibraheim 27th nov
    	if (!books.contains(book)) {
    		throw new LibraryException("This patron has not borrowed this book.");
    	}
    	Loan loan = book.getLoan();
    	
    	if (loan == null) {
    		throw new LibraryException("This patron has not borrowed this book.");
    	}
    	
    	loan.setDueDate(dueDate);
    }

    public void returnBook(Book book) throws LibraryException {
        // TODO: implementation here- 4.6 ibraheim 25th nov
    	if (!books.contains(book)) {
    		throw new LibraryException("This patron has not borrowed this book.");
    		
    	}
    	//8.1 ibraheim 25th dec -- this just gets the date when the book was returned and records it
    	Loan loan = book.getLoan();
    	loan.setReturnDate(LocalDate.now());
    	
    	books.remove(book);
    	book.returnToLibrary();
    }
    
    public void addBook(Book book) {
        // TODO: implementation here- 4.8 ibraheim 27th nov)
    	if (!books.contains(book)) {
    		books.add(book);
    	}
    	
    }
    
    /**
     * Checks whether the patron has been marked as deleted or not
     * @return true if the patron is deleted otherwise return false
     */
    
    public boolean isDeleted() {
    	return deleted;
    }
    
    /**
     * Set the deleted status of a patron
     * 
     * @param deleted is true if a patron is marked as deleted else false
     */
    
    public void setDeleted(boolean deleted) {
    	this.deleted = deleted;
    }
    
    //8.1 ibraheim 25th dec -- this adds saved loans to a patrons history
    public void addLoanHistory(Loan loan) {
    	loanHistory.add(loan);
    }
}
 