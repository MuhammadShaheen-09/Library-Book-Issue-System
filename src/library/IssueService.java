package library;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import library.exceptions.*;

/** Validates input independently of the Swing user interface. */
public final class IssueService {
    public BookIssue issue(String name, String roll, String title, String category,
                           String edition, String issueDate, String returnDate,
                           String remarks)
            throws EmptyFieldException, InvalidRollNumberException,
                   InvalidDateException, NullSelectionException {

        require(name, "Student name");
        require(roll, "Roll number");
        require(title, "Book title");
        require(issueDate, "Issue date");
        require(returnDate, "Return date");

        // A roll number must contain digits only, as specified in the assignment.
        if (!roll.trim().matches("[0-9]+")) {
            throw new InvalidRollNumberException("Roll number must contain digits only (e.g. 10081).");
        }
        // An excessively large number throws the standard NumberFormatException.
        long rollNumber = Long.parseLong(roll.trim());
        if (rollNumber <= 0) {
            throw new InvalidRollNumberException("Roll number must be a positive number.");
        }

        if (category == null || category.isBlank()) {
            throw new NullSelectionException("Please select a book category.");
        }
        if (edition == null || edition.isBlank()) {
            throw new NullSelectionException("Please select New Edition or Old Edition.");
        }

        LocalDate issued;
        LocalDate returned;
        try {
            if (!issueDate.trim().matches("[0-9]{4}-[0-9]{2}-[0-9]{2}") ||
                !returnDate.trim().matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
                throw new InvalidDateException("Enter both dates in YYYY-MM-DD format.");
            }
            issued = LocalDate.parse(issueDate.trim());
            returned = LocalDate.parse(returnDate.trim());
        } catch (DateTimeParseException ex) {
            throw new InvalidDateException("Enter valid dates in YYYY-MM-DD format.", ex);
        }
        if (returned.isBefore(issued)) {
            throw new InvalidDateException("Return date cannot be earlier than the issue date.");
        }
        return new BookIssue(name.trim(), rollNumber, title.trim(), category, edition,
                             issued, returned, remarks == null ? "" : remarks.trim());
    }

    private static void require(String value, String field) throws EmptyFieldException {
        if (value == null || value.isBlank()) {
            throw new EmptyFieldException(field + " is required.");
        }
    }
}
