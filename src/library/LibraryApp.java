package library;

import javax.swing.*;
import java.awt.*;

public final class LibraryApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ex) {
                // The default Swing look and feel remains available.
            }
            JFrame frame = new JFrame("Library Book Issue System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new LibraryForm());
            frame.pack();
            frame.setMinimumSize(new Dimension(760, 680));
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
