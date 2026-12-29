//this class handles saving and loading loan records
package bcu.Sun04.librarysystem.data;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Book;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Loan;
import bcu.Sun04.librarysystem.model.Patron;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class LoanHistoryDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/loan_history.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {

        try (Scanner sc = new Scanner(new File(RESOURCE))) {

            int line_idx = 1;

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);

                if (properties.length != 5) {
                    throw new IOException("Invalid loan history data on line " + line_idx);
                }

                try {
                    int patronId = Integer.parseInt(properties[0]);
                    int bookId = Integer.parseInt(properties[1]);

                    LocalDate startDate = LocalDate.parse(properties[2]);
                    LocalDate dueDate = LocalDate.parse(properties[3]);
                    LocalDate returnDate = LocalDate.parse(properties[4]);

                    Patron patron = library.getPatronByID(patronId);
                    Book book = library.getBookByID(bookId);

                    Loan loan = new Loan(patron, book, startDate, dueDate);
                    loan.setReturnDate(returnDate);

                    patron.addLoanHistory(loan);

                } catch (NumberFormatException | DateTimeParseException ex) {
                    throw new IOException(
                        "Invalid loan history data on line " + line_idx, ex);
                }

                line_idx++;
            }
        }
    }

    @Override
    public void storeData(Library library) throws IOException {

        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {

            for (Patron patron : library.getPatrons()) {

                for (Loan loan : patron.getLoanHistory()) {

                    //only saves completed loans here.
                    //active loans are stored in loans.txt.
                    if (loan.getReturnDate() != null) {

                        out.print(loan.getPatron().getId() + SEPARATOR);
                        out.print(loan.getBook().getId() + SEPARATOR);
                        out.print(loan.getStartDate() + SEPARATOR);
                        out.print(loan.getDueDate() + SEPARATOR);
                        out.println(loan.getReturnDate());
                    }
                }
            }

            if (out.checkError()) {
                throw new IOException("Error saving loan history");
            }
        }
    }
}