package bcu.Sun04.librarysystem.gui;
//class created by Henry 11th dec

//chatgpt used to proofread this class and check for errors (but before completion, found that parameters
// were needed for class and that creating a new jframe was unnecessary
//as it is already implemented , must declare 11th december Henry

import bcu.Sun04.librarysystem.commands.AddBook;

import bcu.Sun04.librarysystem.commands.Command;
import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Patron;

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

public class PatronDataWindow extends JFrame implements ActionListener {
	
	private MainWindow mw;
	private Patron patron;
	private int patronId;
	private String[] splitDetails;
	private String pdetails;
	
	public PatronDataWindow(MainWindow mw, Patron patron) {
		this.mw = mw;
		this.patron = patron;
		this.pdetails = patron.getDetailsLong();
		
		
		
		initialise();
	}
	
	 private void initialise() {
		 
		 

	        try {
	            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
	        } catch (Exception ex) {

	        } 

	        setTitle("Patron details:");
	        setSize(400,150);
	        
	       
	        JTextArea details = new JTextArea(pdetails);
	        details.setEditable(false);
	        add(details);  
	        setLocationRelativeTo(mw);
	        setVisible(true);
	        
	 
	 }
	 
	 //find the patron who loaned the specific book and display the patron details.
	 
	
	
	
	

	@Override
	public void actionPerformed(ActionEvent e) {
	}

}
