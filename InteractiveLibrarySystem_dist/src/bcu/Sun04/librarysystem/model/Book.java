package bcu.Sun04.librarysystem.model;

import java.time.LocalDate;

import bcu.Sun04.librarysystem.main.LibraryException;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publicationYear;
    private String publisher;    // 5.1 - fizzah 03 december (add property and update constructor)

    private Loan loan;
    private boolean deleted = false; //7.1 - ibraheim 17 december

    public Book(int id, String title, String author, String publicationYear, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public String getPublisher() {  // 5.1 - fizzah 03 december (add getter and setter for new property)
		return publisher;
    }
    
    public void setPublisher(String publisher) {
    		this.publisher = publisher;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }

    public String getDetailsLong() {
        // TODO: implementation here- 4.2- ibraheim 25th nov
    	
        return "Book ID #" + id + "\nTitle: " + title + "\nAuthor: " + author + "\nPublication Year: " + publicationYear + "\nPublisher: " + publisher ;
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
  //ai used to explain task Henry 10th dec
    public String getStatus() {
    	//implementation here Henry 10th dec
    	
        if (loan == null) {
        	return ("Avaliable");	
        }
        else {
        	return ("On loan");
        	
        }
    }

    public LocalDate getDueDate() {
        // implementation here Henry 10th dec
    	return loan.getDueDate();
    }
    
    public void setDueDate(LocalDate dueDate) throws LibraryException {
    	//implementation here Henry 10th dec
        loan.setDueDate(dueDate);
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void returnToLibrary() {
        loan = null;
    }

    /**
     * Checks whether the book as been marked as deleted or not
     * 
     * @return true if a book is deleted otherwise return false
     */
    
    public boolean isDeleted() {
    	return deleted;
    }
    
    /**
     * Sets the deleted status of a book
     * @param deleted true to mark the book as deleted or false if not deleted
     */
    
    public void setDeleted(boolean deleted) {
    	this.deleted = deleted;
    }
    
}
