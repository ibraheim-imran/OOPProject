package bcu.Sun04.librarysystem.gui;

import java.awt.Frame;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import javax.swing.AbstractButton;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.JOptionPane;

import bcu.Sun04.librarysystem.data.LibraryData;
import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Loan;
import bcu.Sun04.librarysystem.model.Patron;

public class MainWindow extends JFrame implements ActionListener {

    private JMenuBar menuBar;
    private JMenu adminMenu;
    private JMenu booksMenu;
    private JMenu membersMenu;

    private JMenuItem adminExit;

    private JMenuItem booksView;
    private JMenuItem booksAdd;
    private JMenuItem booksDel;	
    private JMenuItem booksIssue;
    private JMenuItem booksReturn;
    private JMenuItem booksRenew;

    private JMenuItem memView;
    private JMenuItem memAdd;
    private JMenuItem memDel;

    private Library library;


    public MainWindow(Library library) {
    	
   

   
        initialize();
        this.library = library;
    } 
    
    public Library getLibrary() {
        return library;
    }
   

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {

        }

        setTitle("Library Management System");

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        //adding adminMenu menu and menu items
        adminMenu = new JMenu("Admin");
        menuBar.add(adminMenu);

        adminExit = new JMenuItem("Exit");
        adminMenu.add(adminExit);
        adminExit.addActionListener(this);

        // adding booksMenu menu and menu items
        booksMenu = new JMenu("Books");
        menuBar.add(booksMenu);

        booksView = new JMenuItem("View");
        booksAdd = new JMenuItem("Add");
        booksDel = new JMenuItem("Delete");
        booksIssue = new JMenuItem("Issue");
        booksReturn = new JMenuItem("Return");
        booksRenew = new JMenuItem("Renew");
        booksMenu.add(booksView);
        booksMenu.add(booksAdd);
        booksMenu.add(booksDel);
        booksMenu.add(booksIssue);
        booksMenu.add(booksReturn);
        booksMenu.add(booksRenew);
        for (int i = 0; i < booksMenu.getItemCount(); i++) {
            booksMenu.getItem(i).addActionListener(this);
        }

        // adding membersMenu menu and menu items
        membersMenu = new JMenu("Patrons");
        menuBar.add(membersMenu);

        memView = new JMenuItem("View");
        memAdd = new JMenuItem("Add");
        memDel = new JMenuItem("Delete");

        membersMenu.add(memView);
        membersMenu.add(memAdd);
        membersMenu.add(memDel);

        memView.addActionListener(this);
        memAdd.addActionListener(this);
        memDel.addActionListener(this);

        setSize(800, 500);

        setVisible(true);
        setAutoRequestFocus(true);
        toFront();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
/* Uncomment the following line to not terminate the console app when the window is closed */
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);        

    }	

/* Uncomment the following code to run the GUI version directly from the IDE */
 
    public static void main(String[] args) throws IOException, LibraryException {
    	Library library = LibraryData.load();
    	new MainWindow(library);			
   }



    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == adminExit) {
            System.exit(0);
        } else if (ae.getSource() == booksView) {
            displayBooks();
            
        } else if (ae.getSource() == booksAdd) {
            new AddBookWindow(this);
            
        } else if (ae.getSource() == booksDel) {
        	
        		String input = JOptionPane.showInputDialog(   // 7.4 - fizzahm(21 december)
        				this, "Enter the ID of the book you want to delete: ");
        		
        		if (input == null) {
        			return;
        		}
        		
        		try {
        			int id = Integer.parseInt(input.trim());
        			
        			library.deleteBook(id);
        			JOptionPane.showMessageDialog(
        					this, "Book has been deleted sucessfully");
        			displayBooks();
        			
        		} catch (NumberFormatException ex) {
        			JOptionPane.showMessageDialog(
        					this, "please enter a valid book ID");
        		} catch (LibraryException ex) {
        			JOptionPane.showMessageDialog(
        					this, ex.getMessage());
        		}
        				 
        		
        				
            
        } else if (ae.getSource() == booksIssue) {    // 8.2 fizzah (28 december)
        	
        	Book issuedBook = selectAvailableBook();
        	if (issuedBook == null) {
        		return;
        	}
        	
        	Patron borrowingPatron = selectPatron();
        	if (borrowingPatron == null) {
        		return;
        	}
        	
        	try {
        		library.issueBook(
        				issuedBook.getId(),
        				borrowingPatron.getId());
        		JOptionPane.showMessageDialog(this, "book sucessfully issued");
        		displayBooks();
        	}catch (LibraryException e) {
        		JOptionPane.showMessageDialog(this, e.getMessage());
        		
        	}
        	
        
        	
            
            
        } else if (ae.getSource() == booksReturn) {
        	Book returnedBook = selectLoanedBook();
        	returnedBook.returnToLibrary();
        	
        	//return the book to the Library
        
        	
             
            //henry 30th dec 8.4
        } else if (ae.getSource() == booksRenew) {
        	Book renewedBook = selectLoanedBook();
        	//get the current loan
        	Loan patronsLoan = renewedBook.getLoan();
        	//find the patron
        	Patron returningPatron = patronsLoan.getPatron();
        	//renew the patron's loan
        	int loanPeriod = library.getLoanPeriod();
        	LocalDate renewedDueDate = LocalDate.now().plusDays(loanPeriod);
        	try {
				returningPatron.renewBook(renewedBook, renewedDueDate);
				//test
				JOptionPane.showMessageDialog(this, "Book successfully renewed");
			} catch (LibraryException e) {
				JOptionPane.showMessageDialog(
        				this, e.getMessage()
        				);
			}
        
        
        } else if (ae.getSource() == memView) {
        	//henry 10th december
        	displayPatrons();
            
            
        } else if (ae.getSource() == memAdd) {
        	//henry 10th december 
        	new AddPatronWindow(this);
            
            
        } else if (ae.getSource() == memDel) {
        		String input = JOptionPane.showInputDialog(    // 7.4 fizzah (21 december)
        				this, "Enter the id of the patron you want to delete: ");
        		
        		if (input == null) {
        			return;
        		}
        		
        		try {
        			int id = Integer.parseInt(input.trim());
        			
        			library.deletePatron(id);
        			
        			JOptionPane.showMessageDialog(
        					this, "the patron has been deleteed sucessfully");
        			
        			displayPatrons();
        		} catch (NumberFormatException ex) {
        			
        			JOptionPane.showMessageDialog(
        					this, "Please enter a valid patron ID");
        			
        		} catch (LibraryException ex) {
        			
        			JOptionPane.showMessageDialog(
        					this, ex.getMessage());
        		}
            
        }
    }
    
    public void displayBooks() {
        List<Book> booksList = new ArrayList<>();
        
        for (Book book : library.getBooks()) {
        	if (!book.isDeleted()) {
        		booksList.add(book);
        	}
        }
        // headers for the table
        String[] columns = new String[]{"ID", "Title", "Author", "Pub Date", "Status"};

        Object[][] data = new Object[booksList.size()][5];
        for (int i = 0; i < booksList.size(); i++) {
            Book book = booksList.get(i);
            data[i][0] = book.getId();
            data[i][1] = book.getTitle();
            data[i][2] = book.getAuthor();
            data[i][3] = book.getPublicationYear();
            data[i][4] = book.getStatus();
   
        }
        JTable table = new JTable(data, columns) {
        //implementation Henry 11th December 6.1 (ai used to help figure out what to do for task and needs declaring)
        //this code was tested with code which is now commented in LibraryData.java
        @Override
        //table set to read only 
        public boolean isCellEditable(int row, int column) {
        	return false;
        }};
        this.getContentPane().removeAll();
        this.getContentPane().add(new JScrollPane(table));
        this.revalidate();
        
        table.addMouseListener(new MouseAdapter() {
        	@Override
        	public void mouseClicked(MouseEvent e) {
        		//ensure only works if double click (table had to be set to read only for this)
        		if (e.getClickCount() <= 2) {
        			//find out which row was clicked
        			int row = table.getSelectedRow();
        			if (row == -1) {
        				return;
        				}
        			//find out which book was selected
        			int rowData = table.convertRowIndexToModel(row);
        			Book selectedBook = booksList.get(rowData);
        			//find out if the book is on a loan
        			if (selectedBook.isOnLoan()) {
        				System.out.println(selectedBook.getStatus());
        				//find the patron this book is loaned to
        				Loan currentloan = selectedBook.getLoan();
        				Patron currentPatron = currentloan.getPatron();
        				//ai helped with finding first parameter
        				new PatronDataWindow(MainWindow.this, currentPatron);
        				}
        			else System.out.println(selectedBook.getStatus());
        		  
        	}}
        });
       
        	}

    //implementation Henry 10th December 6.2
    public void displayPatrons() {
    		List<Patron> patronsList = new ArrayList<>();
    
    			for (Patron patron : library.getPatrons()) {
    				if (!patron.isDeleted()) {
    					patronsList.add(patron);
    				}
    			}
        // headers for the table
        String[] columns = new String[]{"Name", "Phone", "Loaned Books", "Id"};

        Object[][] data = new Object[patronsList.size()][4];
        for (int i = 0; i < patronsList.size(); i++) {
            Patron patron = patronsList.get(i);
            List<Book> countablelist = patron.getBooks();
            data[i][0] = patron.getName();
            data[i][1] = patron.getPhone();
            data[i][2] = countablelist.size();
            data[i][3] = patron.getId();
        }

        JTable table = new JTable(data, columns) {
        @Override 
        public boolean isCellEditable(int row, int column) {
        	return false;
        }};
        this.getContentPane().removeAll();
        this.getContentPane().add(new JScrollPane(table));
        this.revalidate();
      //implementation Henry 12th December 6.3
        
        table.addMouseListener(new MouseAdapter() {
        	@Override
        	public void mouseClicked(MouseEvent e) {
        		//only works if double click
        		if (e.getClickCount() <= 2) {
        			//find out which row was clicked
        			int row = table.getSelectedRow();
        			if (row == -1) {
        				return;
        				}
        			//find out which patron was selected
        			int rowData = table.convertRowIndexToModel(row);
        			Patron selectedPatron = patronsList.get(rowData);
        			List <Book>patronBooks = selectedPatron.getBooks();
        			new BookDataWindow(MainWindow.this, patronBooks);
        		
        				}
      
        		  
        	}
        });
        
  
        	
        }
    //henry 30th december 
    private List<Book> getLoanedBooks() {
    	List<Book> loanedBookList = new ArrayList<>();
    	for (Book book : library.getBooks()) {
    	
    		if (book.isOnLoan() && !(book.isDeleted())){
    			loanedBookList.add(book);
    		}
    	}
		return loanedBookList;
    	 
    }
    private Book selectLoanedBook() {
    	List<Book> loanedBookSelection = getLoanedBooks();
    	if (loanedBookSelection.isEmpty()) {
    		JOptionPane.showMessageDialog(
    				null, 
    				"No books are on a loan",
    				null, 
    				JOptionPane.ERROR_MESSAGE);
    		return null;
    	}
    	Book[] options = loanedBookSelection.toArray(new Book[0]);
    	String[] bookTitles = new String[options.length];
    	for (int i = 0; i < options.length; i++) {
    		bookTitles[i] = options[i].getTitle();
    		
    	}
    	//string needed because otherwise it would display the book object itself	
    	String selectedBookTitle = (String) JOptionPane.showInputDialog(
    			null, 
    			"Select Book",
    			"Book",
    			JOptionPane.PLAIN_MESSAGE,
    			null,
    			bookTitles,
    			bookTitles[0]);
    	for (Book selectedBook : options){
    		if (selectedBook.getTitle().equals(selectedBookTitle)){
    			return selectedBook;
    	}
    	
    	}
		return null;
		}
    
    private Book selectAvailableBook() {    //8.2 fizzah 28 december
    	
    	List<Book> availableBooks = new ArrayList<>();
    	
    	for (Book book :  library.getBooks()){
    		if (!book.isOnLoan( )&& !book.isDeleted()) {
    			availableBooks.add(book);
    		}
    	
    	}
    	
    	if (availableBooks.isEmpty()) {
    		JOptionPane.showMessageDialog(this , "There are no books available");
    		return null;
    	}
    	
    	String[] bookTitles = new String[availableBooks.size()];
    	
    	for (int i = 0; i < availableBooks.size(); i++){
    		bookTitles[i] = availableBooks.get(i).getId() + " - " + availableBooks.get(i).getTitle();
    		
    	}
    	
    	String selectBook = (String) JOptionPane.showInputDialog(this, "Select a book", "Issue Book", JOptionPane.PLAIN_MESSAGE, null, bookTitles, bookTitles[0]);
    	
    	if (selectBook == null) {
    		return null;
    	}
    	
    	for (int i = 0; i < bookTitles.length; i++) {
    		if (bookTitles[i].equals(selectBook)) {
    			return availableBooks.get(i);
    		}
    		
    	}
    	
    	return null;
    }
    
    
   private  Patron selectPatron() {   // 8.2 fizzah 28 december 
    	List<Patron> patrons = new ArrayList<>(); {
    		for (Patron patron : library.getPatrons()) {
    			if (!patron.isDeleted()) {
    				patrons.add(patron);
    			}
    		}
    		
    		if (patrons.isEmpty()) {
    			JOptionPane.showMessageDialog(this, "there are no available patrons");
    			return null;
    		}
    		
    		String[] patronNames = new String[patrons.size()];
    		for (int i = 0; i < patrons.size(); i++){
        		patronNames[i] = patrons.get(i).getId() + " - " + patrons.get(i).getName();
        		
        	}
        	
        	String selectedPatron = (String) JOptionPane.showInputDialog(this, "Select a patron", "Issue Book", JOptionPane.PLAIN_MESSAGE, null, patronNames, patronNames[0]);
        	
        	if (selectedPatron == null) {
        		return null;
        	}
        	
        	for (int i = 0; i < patronNames.length; i++) {
        		if (patronNames[i].equals(selectedPatron)) {
        			return patrons.get(i);
        		}
        		
        	}
        	
        	return null;
        }
    			
    		}
    }
    
    
    
    


   