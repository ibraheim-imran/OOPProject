package bcu.Sun04.librarysystem.gui;

import bcu.Sun04.librarysystem.commands.AddBook;

import bcu.Sun04.librarysystem.commands.Command;
import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Loan;
import bcu.Sun04.librarysystem.model.Patron;
import bcu.Sun04.librarysystem.model.Book;

import java.util.*;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
//Implementation Henry 12th December 6.3
public class BookDataWindow extends JFrame implements ActionListener {
	
	private MainWindow mw;
	private List<Book> loanedBooks;
	
	public BookDataWindow(MainWindow mw, List<Book> loanedBooks) {
		this.mw = mw;
		this.loanedBooks = loanedBooks;
		initialise();
	}
	
	 private void initialise() {

	        try {
	            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
	        } catch (Exception ex) {

	        } 

	        setTitle("Patron's loaned books:");
	        setSize(400,150);
	        
	        String patronsBookList = ("");
	        
	        for (int i = 0; i < loanedBooks.size(); i++) {
	            Book book = loanedBooks.get(i);
	            patronsBookList += (book.getTitle()
	            		+ " due for return on: " 
	            		+ book.getDueDate()
	            		//create newline
	            		+ ".\n");
	          
	       
	        }
	        JTextArea details = new JTextArea(patronsBookList);
	        setVisible(true);
	        details.setEditable(false);
	        add(details);  
	        setLocationRelativeTo(mw);

	 
	        
	        
	 
	 }
	 
	 
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	

	@Override
	public void actionPerformed(ActionEvent e) {
	}
	

}
