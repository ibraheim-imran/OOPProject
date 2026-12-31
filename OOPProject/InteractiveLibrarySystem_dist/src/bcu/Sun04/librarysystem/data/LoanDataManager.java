package bcu.Sun04.librarysystem.data;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.*;

import java.time.LocalDate;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LoanDataManager implements DataManager {
    
    public final String RESOURCE = "./resources/data/loans.txt";
//implementations Henry 14th december
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
    	try (Scanner sc = new Scanner(new File(RESOURCE))) {
    		int line_idx = 1;
    		
    		while (sc.hasNextLine()) {
    			String line = sc.nextLine();
    			String[] properties = line.split(SEPARATOR, -1);
    			
    			if (properties.length != 4) {
    				throw new IOException("Invalid input");
    			}
    		
    			try {
    			int patronId = Integer.parseInt(properties[0]);
    			int bookId = Integer.parseInt(properties[1]);
    			LocalDate startDate = LocalDate.parse(properties[2]);
    			LocalDate dueDate = LocalDate.parse(properties[3]);
    			Patron patron = library.getPatronByID(patronId);
    			Book book = library.getBookByID(bookId);
    			
    			Loan loan = new Loan (patron, book, startDate, dueDate);
    			book.setLoan(loan);
    			patron.addBook(book);
    			patron.addLoanHistory(loan);
    			
    			}
    			
    		
    				
    			catch (NumberFormatException ex) {
    				throw new LibraryException("Unable to parse patron id " + properties[0] + " on line " + line_idx + "\nError: " + ex);
    			}
    			line_idx++;
    			}
    			
    		}}
    	

    @Override
    public void storeData(Library library) throws IOException {
    	try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
    		for (Book book : library.getBooks()) {
    			 if (book.isOnLoan()) {

    	                Loan loan = book.getLoan();

    	                int patronId = loan.getPatron().getId();
    	                out.print(patronId + SEPARATOR);

    	                int bookId = loan.getBook().getId();
    	                out.print(bookId + SEPARATOR);

    	                LocalDate startdate = loan.getStartDate();
    	                LocalDate duedate = loan.getDueDate();

    	                out.println(startdate + SEPARATOR + duedate); 
    			 }
    			 }
    	if (out.checkError()) {
    		throw new IOException("Error");
    	}
    	}
    	}
    }
 