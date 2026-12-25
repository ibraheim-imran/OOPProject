package bcu.Sun04.librarysystem.model;

import java.time.LocalDate;

public class Loan {
    
    private Patron patron;
    private Book book;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(Patron patron, Book book, LocalDate startDate, LocalDate dueDate) {
        // TODO: implementation here-4.5-ibraheim 25th nov
    	this.patron = patron;
    	this.book = book;
    	this.startDate = startDate;
    	this.dueDate = dueDate;
    }
    
    // TODO: implementation of Getter and Setter methods-4.5-ibraheim 25th nov
    public Patron getPatron() {
    	return patron;
    	
    }
    
    public Book getBook() {
    	return book;
    }
    
    public LocalDate getStartDate() {
    	return startDate;
    }
    
    public LocalDate getDueDate() {
    	return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
    	this.dueDate = dueDate;
    }
    
    //8.1 ibraheim 25th dec
    
    public LocalDate getReturnDate() {
    	return returnDate;
    }
    
    public void setReturnDate(LocalDate returnDate) {
    	this.returnDate = returnDate;
    }
    
}
 