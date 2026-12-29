package library;

import library.exceptions.*;

public final class ValidationTest {
    private static final IssueService SERVICE = new IssueService();
    private static int passed;
    @FunctionalInterface interface Action { void run() throws Exception; }

    private static BookIssue make(String name, String roll, String title, String category,
                                  String edition, String start, String end) throws Exception {
        return SERVICE.issue(name, roll, title, category, edition, start, end, "");
    }
    private static void check(String label, Class<? extends Throwable> expected, Action action) {
        try {
            action.run();
            if (expected != null) throw new AssertionError(label + ": expected " + expected.getSimpleName());
        } catch (Throwable ex) {
            if (expected == null || !expected.isInstance(ex)) {
                throw new AssertionError(label + ": wrong outcome", ex);
            }
        }
        passed++;
        System.out.println("PASS: " + label);
    }
    public static void main(String[] args) {
        check("Valid issue", null, () -> {
            BookIssue book = make("Muhammad", "10081", "Java Basics", "Programming", "New Edition", "2026-12-29", "2027-01-12");
            if (book.rollNumber() != 10081 || !book.bookTitle().equals("Java Basics"))
                throw new AssertionError("incorrect validated record");
        });
        check("Empty name", EmptyFieldException.class,
            () -> make("", "10081", "Java Basics", "Programming", "New Edition", "2026-12-29", "2027-01-12"));
        check("Blank book title", EmptyFieldException.class,
            () -> make("Muhammad", "10081", " ", "Programming", "New Edition", "2026-12-29", "2027-01-12"));
        check("Alphabetic roll number", InvalidRollNumberException.class,
            () -> make("Muhammad", "ABC81", "Java Basics", "Programming", "New Edition", "2026-12-29", "2027-01-12"));
        check("Zero roll number", InvalidRollNumberException.class,
            () -> make("Muhammad", "0", "Java Basics", "Programming", "New Edition", "2026-12-29", "2027-01-12"));
        check("Overflow during number conversion", NumberFormatException.class,
            () -> make("Muhammad", "999999999999999999999999", "Java Basics", "Programming", "New Edition", "2026-12-29", "2027-01-12"));
        check("No category", NullSelectionException.class,
            () -> make("Muhammad", "10081", "Java Basics", null, "New Edition", "2026-12-29", "2027-01-12"));
        check("No edition", NullSelectionException.class,
            () -> make("Muhammad", "10081", "Java Basics", "Programming", null, "2026-12-29", "2027-01-12"));
        check("Return date before issue date", InvalidDateException.class,
            () -> make("Muhammad", "10081", "Java Basics", "Programming", "New Edition", "2026-12-29", "2026-12-28"));
        check("Invalid calendar date", InvalidDateException.class,
            () -> make("Muhammad", "10081", "Java Basics", "Programming", "New Edition", "2026-02-30", "2027-01-12"));
        check("Invalid date format", InvalidDateException.class,
            () -> make("Muhammad", "10081", "Java Basics", "Programming", "New Edition", "29/12/2026", "2027-01-12"));
        System.out.println("All " + passed + " tests passed.");
    }
}
