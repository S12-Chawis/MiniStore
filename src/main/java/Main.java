import view.MenuView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Ensure Swing runs on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MenuView menu = new MenuView();
            menu.showMenu();
        });
    }
}
