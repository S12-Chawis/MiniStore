package controller;

import model.ProductModel;
import service.InventoryService;
import service.InventoryServiceImpl;

import javax.swing.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProductController {

    private final InventoryService service = new InventoryServiceImpl();

    public void addProduct(String name, String priceStr, String stockStr) {
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name cannot be empty.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            BigDecimal price = new BigDecimal(priceStr.trim());
            int stock = Integer.parseInt(stockStr.trim());
            if (price.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(null, "Price must be non-negative.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (stock < 0) {
                JOptionPane.showMessageDialog(null, "Stock must be >= 0.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                ProductModel created = service.addProduct(name.trim(), price, stock);
                if (created != null) {
                    JOptionPane.showMessageDialog(null, "Product created with ID: " + created.getId(), "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Product could not be created.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                handleSQLExceptionOnCreate(ex);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Price or stock is not a valid number.", "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void listAll() {
        try {
            List<ProductModel> products = service.listAll();
            if (products.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Inventory is empty.", "Inventory", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (ProductModel p : products) {
                sb.append(p.toString()).append("\n");
            }
            JTextArea ta = new JTextArea(sb.toString());
            ta.setEditable(false);
            JOptionPane.showMessageDialog(null, ta, "Inventory", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updatePrice(String idStr, String priceStr) {
        try {
            int id = Integer.parseInt(idStr.trim());
            BigDecimal price = new BigDecimal(priceStr.trim());
            if (price.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(null, "Price must be non-negative.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                boolean ok = service.updatePrice(id, price);
                if (ok) JOptionPane.showMessageDialog(null, "Price updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                else JOptionPane.showMessageDialog(null, "Product not found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID or price is not a valid number.", "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void updateStock(String idStr, String stockStr) {
        try {
            int id = Integer.parseInt(idStr.trim());
            int stock = Integer.parseInt(stockStr.trim());
            if (stock < 0) {
                JOptionPane.showMessageDialog(null, "Stock must be >= 0.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                boolean ok = service.updateStock(id, stock);
                if (ok) JOptionPane.showMessageDialog(null, "Stock updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                else JOptionPane.showMessageDialog(null, "Product not found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID or stock is not a valid number.", "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void deleteProduct(String idStr) {
        try {
            int id = Integer.parseInt(idStr.trim());
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete product ID " + id + "?", "Confirm delete", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;
            try {
                boolean ok = service.deleteProduct(id);
                if (ok) JOptionPane.showMessageDialog(null, "Product deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                else JOptionPane.showMessageDialog(null, "Product not found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID is not a valid number.", "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void searchByName(String text) {
        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Search text cannot be empty.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            List<ProductModel> results = service.searchByName(text.trim());
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No products found.", "Search", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (ProductModel p : results) sb.append(p.toString()).append("\n");
            JTextArea ta = new JTextArea(sb.toString());
            ta.setEditable(false);
            JOptionPane.showMessageDialog(null, ta, "Search results", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showSummaryAndExit() {
        int creates = service.getCreateCount();
        int updates = service.getUpdateCount();
        int deletes = service.getDeleteCount();
        String summary = String.format("Operations summary:\nCreates: %d\nUpdates: %d\nDeletes: %d", creates, updates, deletes);
        JOptionPane.showMessageDialog(null, summary, "Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleSQLExceptionOnCreate(SQLException ex) {
        // Check for unique constraint violation message in SQL state or exception class
        String lower = ex.getMessage() == null ? "" : ex.getMessage().toLowerCase();
        if (ex instanceof java.sql.SQLIntegrityConstraintViolationException ||
                lower.contains("duplicate") || lower.contains("unique")) {
            JOptionPane.showMessageDialog(null, "Product name already exists (unique constraint).", "Validation", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
