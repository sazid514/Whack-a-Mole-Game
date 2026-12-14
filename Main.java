

import ui.GameFrame;

import javax.swing.SwingUtilities;

/**
 * Program-er entry point.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameFrame().setVisible(true));
    }
}
