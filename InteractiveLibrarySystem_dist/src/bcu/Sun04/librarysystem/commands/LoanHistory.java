package bcu.Sun04.librarysystem.commands;

import java.time.LocalDate;
import java.util.List;

import bcu.Sun04.librarysystem.main.LibraryException;
import bcu.Sun04.librarysystem.model.Library;
import bcu.Sun04.librarysystem.model.Loan;
import bcu.Sun04.librarysystem.model.Patron;

public class LoanHistory implements Command {

    private final int patronID;

    public LoanHistory(int patronID) {
        this.patronID = patronID;
    }

    @Override
    public boolean modifiesData() {
        return false;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Patron patron = library.getPatronByID(patronID);
        List<Loan> history = patron.getLoanHistory();

        System.out.println("\nLoan history for: " + patron.getName());
        System.out.println("---------------------------------------------");

        if (history.isEmpty()) {
            System.out.println("This patron has no loan history.");
            return;
        }

        for (Loan loan : history) {
            System.out.println("Book: " + loan.getBook().getTitle());
            System.out.println("Borrowed: " + loan.getStartDate());
            System.out.println("Due: " + loan.getDueDate());

            if (loan.getReturnDate() == null) {
                System.out.println("Status: Currently borrowed");
            } else {
                System.out.println("Returned: " + loan.getReturnDate());
            }

            System.out.println("---------------------------------------------");
        }
    }
}