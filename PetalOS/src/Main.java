import ui.MainFrame;

import javax.swing.SwingUtilities;

/**
 * PetalOS entry point.
 * Make sure petalos_db has been created (run sql/schema.sql) and the
 * MySQL Connector/J jar is on your classpath before running this.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}