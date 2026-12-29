package library;

import java.time.LocalDate;

/** Validated data for one issue operation. */
public record BookIssue(String studentName, long rollNumber, String bookTitle,
                        String category, String edition, LocalDate issueDate,
                        LocalDate returnDate, String remarks) {}
