package library;

import library.exceptions.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

public final class LibraryForm extends JPanel {
    private static final Color NAVY = new Color(26, 44, 68);
    private static final Color BACKGROUND = new Color(240, 244, 248);
    private static final Color TEAL = new Color(16, 117, 113);
    private static final Color MUTED = new Color(79, 94, 113);
    private static final Color INK = new Color(30, 43, 61);

    private final JTextField name = field();
    private final JTextField roll = field();
    private final JTextField title = field();
    private final JComboBox<String> category = new JComboBox<>(new String[]{
            "Select category", "Programming", "AI", "Databases", "Networking", "Other"
    });
    private final JRadioButton newEdition = new JRadioButton("New Edition");
    private final JRadioButton oldEdition = new JRadioButton("Old Edition");
    private final ButtonGroup edition = new ButtonGroup();
    private final JTextField issueDate = field();
    private final JTextField returnDate = field();
    private final JTextArea remarks = new JTextArea(3, 20);
    private final JLabel status = new JLabel("Ready to issue a book.");
    private final IssueService service = new IssueService();

    public LibraryForm() {
        super(new BorderLayout());
        setBackground(BACKGROUND);
        setPreferredSize(new Dimension(860, 720));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(23, 30, 22, 30));
        JLabel titleLabel = new JLabel("Library Book Issue System");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.add(titleLabel, BorderLayout.NORTH);
        JLabel subtitle = new JLabel("Student borrowing desk  /  New issue request");
        subtitle.setForeground(new Color(204, 220, 233));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setBorder(new EmptyBorder(5, 0, 0, 0));
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(20, 27, 15, 27));
        GridBagConstraints outer = new GridBagConstraints();
        outer.gridx = 0; outer.gridy = 0; outer.weightx = 1; outer.weighty = 1;
        outer.fill = GridBagConstraints.BOTH;

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(212, 222, 232)),
                new EmptyBorder(18, 22, 14, 22)));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL; c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = new Insets(0, 0, 10, 0);
        form.add(section("Student details"), c);
        addCell(form, 0, 1, "Student Name *", name);
        addCell(form, 1, 1, "Roll Number * (digits only)", roll);

        c.gridy = 2; c.insets = new Insets(12, 0, 7, 0);
        form.add(section("Book details"), c);
        addCell(form, 0, 3, "Book Title *", title);
        addCell(form, 1, 3, "Book Category *", category);

        JPanel types = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        types.setBackground(Color.WHITE);
        newEdition.setBackground(Color.WHITE); oldEdition.setBackground(Color.WHITE);
        edition.add(newEdition); edition.add(oldEdition);
        types.add(newEdition); types.add(oldEdition);
        c.gridy = 4; c.insets = new Insets(6, 0, 3, 0);
        form.add(labeled("Book Type *", types), c);

        c.gridy = 5; c.insets = new Insets(9, 0, 7, 0);
        form.add(section("Borrowing period"), c);
        addCell(form, 0, 6, "Issue Date * (YYYY-MM-DD)", issueDate);
        addCell(form, 1, 6, "Return Date * (YYYY-MM-DD)", returnDate);

        remarks.setLineWrap(true); remarks.setWrapStyleWord(true);
        remarks.setFont(new Font("SansSerif", Font.PLAIN, 13));
        remarks.setBorder(new EmptyBorder(5, 7, 5, 7));
        JScrollPane scroll = new JScrollPane(remarks);
        scroll.setPreferredSize(new Dimension(200, 62));
        c.gridy = 7; c.insets = new Insets(6, 0, 6, 0); c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        form.add(labeled("Remarks (optional)", scroll), c);
        content.add(form, outer);
        add(content, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(0, 29, 17, 29));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 0));
        buttons.setOpaque(false);
        JButton issue = button("Issue Book", TEAL, Color.WHITE);
        JButton reset = button("Reset", new Color(225, 232, 239), INK);
        JButton exit = button("Exit", new Color(225, 232, 239), INK);
        buttons.add(issue); buttons.add(reset); buttons.add(exit);
        status.setForeground(MUTED);
        status.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.add(status, BorderLayout.CENTER); footer.add(buttons, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
        issue.addActionListener(e -> submit());
        reset.addActionListener(e -> reset());
        exit.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (w != null) w.dispose();
        });
        reset();
    }

    private static JTextField field() {
        JTextField f = new JTextField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setPreferredSize(new Dimension(230, 34));
        return f;
    }
    private static JLabel section(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 15)); l.setForeground(TEAL);
        return l;
    }
    private static JPanel labeled(String text, Component field) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setOpaque(false);
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        l.setForeground(INK);
        l.setLabelFor(field);
        p.add(l, BorderLayout.NORTH); p.add(field, BorderLayout.CENTER);
        return p;
    }
    private static void addCell(JPanel form, int column, int row, String label, Component field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column; c.gridy = row; c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL; c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = new Insets(0, column == 1 ? 9 : 0, 4, column == 0 ? 9 : 0);
        form.add(labeled(label, field), c);
    }
    private static JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBackground(bg); b.setForeground(fg);
        b.setOpaque(true); b.setContentAreaFilled(true);
        b.setFocusPainted(true);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        return b;
    }

    private void submit() {
        boolean success = false;
        status.setText("Validating issue request...");
        try {
            String selectedCategory = category.getSelectedIndex() <= 0
                    ? null : (String) category.getSelectedItem();
            String selectedType = newEdition.isSelected() ? "New Edition"
                    : oldEdition.isSelected() ? "Old Edition" : null;
            BookIssue book = service.issue(name.getText(), roll.getText(), title.getText(),
                    selectedCategory, selectedType, issueDate.getText(), returnDate.getText(),
                    remarks.getText());
            success = true;
            JOptionPane.showMessageDialog(this,
                    "Book issued successfully!\n\nStudent: " + book.studentName()
                    + "\nRoll number: " + book.rollNumber()
                    + "\nBook: " + book.bookTitle()
                    + "\nCategory: " + book.category()
                    + "\nEdition: " + book.edition()
                    + "\nReturn date: " + book.returnDate(),
                    "Issue Confirmed", JOptionPane.INFORMATION_MESSAGE);
        } catch (EmptyFieldException ex) {
            error("Empty Field", ex.getMessage());
        } catch (InvalidRollNumberException ex) {
            error("Invalid Roll Number", ex.getMessage());
        } catch (InvalidDateException ex) {
            error("Invalid Date", ex.getMessage());
        } catch (NullSelectionException ex) {
            error("Missing Selection", ex.getMessage());
        } catch (NumberFormatException ex) {
            error("Invalid Numeric Value", "Roll number exceeds the supported numeric range. Enter a shorter positive number.");
        } finally {
            // Executes after either a successful or failed validation attempt.
            status.setText("Operation Completed — " + (success ? "book issued." : "please correct the input."));
            status.setForeground(success ? TEAL : new Color(160, 58, 45));
        }
    }

    private void error(String heading, String message) {
        JOptionPane.showMessageDialog(this, message, heading, JOptionPane.ERROR_MESSAGE);
    }

    private void reset() {
        name.setText(""); roll.setText(""); title.setText(""); remarks.setText("");
        category.setSelectedIndex(0); edition.clearSelection();
        issueDate.setText(LocalDate.now().toString());
        returnDate.setText(LocalDate.now().plusDays(14).toString());
        status.setText("Ready to issue a book."); status.setForeground(MUTED);
        name.requestFocusInWindow();
    }
}
