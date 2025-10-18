package service;

import model.ProductModel;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public interface InventoryService {
    ProductModel addProduct(String name, BigDecimal price, int stock) throws SQLException;
    List<ProductModel> listAll() throws SQLException;
    boolean updatePrice(int id, BigDecimal newPrice) throws SQLException;
    boolean updateStock(int id, int newStock) throws SQLException;
    boolean deleteProduct(int id) throws SQLException;
    List<ProductModel> searchByName(String text) throws SQLException;
    ProductModel findById(int id) throws SQLException;

    // counters for summary
    int getCreateCount();
    int getUpdateCount();
    int getDeleteCount();
}
