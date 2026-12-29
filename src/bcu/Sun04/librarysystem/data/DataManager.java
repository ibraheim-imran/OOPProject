package bcu.Sun04.librarysystem.data;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;

import java.io.IOException;

public interface DataManager {
    
    public static final String SEPARATOR = "::";
    
    public void loadData(Library library) throws IOException, LibraryException;
    public void storeData(Library library) throws IOException;
}
 