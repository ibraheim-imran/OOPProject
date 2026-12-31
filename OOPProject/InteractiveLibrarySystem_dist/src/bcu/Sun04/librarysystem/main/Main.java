package bcu.Sun04.librarysystem.main;

import bcu.Sun04.librarysystem.commands.Command;
import bcu.Sun04.librarysystem.data.LibraryData;
import bcu.Sun04.librarysystem.model.Library;

import java.io.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) throws IOException, LibraryException {
        
        Library library = LibraryData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Library system");
        System.out.println("Enter 'help' to see a list of available commands.");
        while (true) {
            System.out.print("> ");
            String line = br.readLine();
            if (line.equals("exit")) {
                break;
            }

            try {
                Command command = CommandParser.parse(line);
                command.execute(library, LocalDate.now());  
                if (command.modifiesData() == true){
                	 LibraryData.store(library);
                }
            } catch (LibraryException ex) {
                System.out.println(ex.getMessage());
            }
            catch (IOException ex) {
            	System.out.println(ex.getMessage() + " ... Rollback Initiated");
            	library = LibraryData.load();//henry 14th december
            	System.out.println("Books/Patrons successfully added");
            }
        }
        
       
        System.exit(0);
    }
}
 