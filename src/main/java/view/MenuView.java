package view;

import controller.ProductController;

import javax.swing.*;

public class MenuView {

    private final ProductController controller = new ProductController();

    public void showMenu() {
        String menu = "Mini Shop - Menu\n\n" +
                "1 - Add product\n" +
                "2 - List inventory\n" +
                "3 - Update price\n" +
                "4 - Update stock\n" +
                "5 - Delete product\n" +
                "6 - Search product by name\n" +
                "7 - Exit (show summary)\n\n" +
                "Choose an option (1-7):";

        while (true) {
            String choice = JOptionPane.showInputDialog(null, menu, "Mini Shop", JOptionPane.QUESTION_MESSAGE);
            if (choice == null) {
                // user pressed cancel, ask if they want to exit
                int confirm = JOptionPane.showConfirmDialog(null, "Do you want to exit and see the summary?", "Exit", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    controller.showSummaryAndExit();
                    break;
                } else {
                    continue;
                }
            }
            choice = choice.trim();
            if (choice.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter an option (1-7).", "Validation", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            switch (choice) {
                case "1" -> handleAdd();
                case "2" -> controller.listAll();
                case "3" -> handleUpdatePrice();
                case "4" -> handleUpdateStock();
                case "5" -> handleDelete();
                case "6" -> handleSearch();
                case "7" -> {
                    controller.showSummaryAndExit();
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid option. Choose 1-7.", "Validation", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void handleAdd() {
        String name = JOptionPane.showInputDialog(null, "Enter product name:", "Add product", JOptionPane.QUESTION_MESSAGE);
        if (name == null) return;
        String price = JOptionPane.showInputDialog(null, "Enter price (e.g. 12.50):", "Add product", JOptionPane.QUESTION_MESSAGE);
        if (price == null) return;
        String stock = JOptionPane.showInputDialog(null, "Enter stock (integer >= 0):", "Add product", JOptionPane.QUESTION_MESSAGE);
        if (stock == null) return;
        controller.addProduct(name, price, stock);
    }

    private void handleUpdatePrice() {
        String id = JOptionPane.showInputDialog(null, "Enter product ID to update price:", "Update price", JOptionPane.QUESTION_MESSAGE);
        if (id == null) return;
        String price = JOptionPane.showInputDialog(null, "Enter new price (e.g. 9.99):", "Update price", JOptionPane.QUESTION_MESSAGE);
        if (price == null) return;
        controller.updatePrice(id, price);
    }

    private void handleUpdateStock() {
        String id = JOptionPane.showInputDialog(null, "Enter product ID to update stock:", "Update stock", JOptionPane.QUESTION_MESSAGE);
        if (id == null) return;
        String stock = JOptionPane.showInputDialog(null, "Enter new stock (integer >= 0):", "Update stock", JOptionPane.QUESTION_MESSAGE);
        if (stock == null) return;
        controller.updateStock(id, stock);
    }

    private void handleDelete() {
        String id = JOptionPane.showInputDialog(null, "Enter product ID to delete:", "Delete product", JOptionPane.QUESTION_MESSAGE);
        if (id == null) return;
        controller.deleteProduct(id);
    }

    private void handleSearch() {
        String text = JOptionPane.showInputDialog(null, "Enter text to search by name:", "Search", JOptionPane.QUESTION_MESSAGE);
        if (text == null) return;
        controller.searchByName(text);
    }
}
