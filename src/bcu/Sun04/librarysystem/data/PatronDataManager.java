package bcu.Sun04.librarysystem.data;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Patron;
import bcu.Sun04.librarysystem.model.Library;

import java.io.IOException;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here -4.8 ibraheim 27th nov
    	try (Scanner sc = new Scanner(new File(RESOURCE))) {
    		int line_idx = 1;
    		
    		while (sc.hasNextLine()) {
    			String line = sc.nextLine();
    			String[] properties = line.split(SEPARATOR, -1);
    			
    			try {
    				int id = Integer.parseInt(properties[0]);
    				String name = properties[1];
    				String phone = properties[2];
    				String email = properties[3];   // 5.2 - fizzah 03 december (update file loading)
    				
    				Patron patron = new Patron(id, name, phone, email);
    				patron.setDeleted(Boolean.parseBoolean(properties[4]));
    				library.addPatron(patron);

    			} catch (NumberFormatException ex) {
    				throw new LibraryException("Unable to parse patron id " + properties[0] + " on line " + line_idx + "\nError: " + ex);
    			}
    			line_idx++;
    		}
    	}
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here- 4.8 ibraheim 27th nov
    	try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
    		for (Patron patron : library.getPatrons()) {
    			out.print(patron.getId() + SEPARATOR);
    			out.print(patron.getName() + SEPARATOR);
    			out.print(patron.getPhone() + SEPARATOR);
    			out.print(patron.getEmail() + SEPARATOR);     // 5.2 - fizzah 03 december (update file saving)
    			out.print(patron.isDeleted());
    			out.println();
    			
    		}
    	}
    }
}
 