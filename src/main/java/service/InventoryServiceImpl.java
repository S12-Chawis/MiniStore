package service;

import dao.ProductRepositoryImpl;
import model.ProductModel;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class InventoryServiceImpl implements InventoryService {

    private final ProductRepositoryImpl repository = new ProductRepositoryImpl();
    private int createCount = 0;
    private int updateCount = 0;
    private int deleteCount = 0;

    @Override
    public ProductModel addProduct(String name, BigDecimal price, int stock) throws SQLException {
        ProductModel p = new ProductModel(name, price, stock);
        ProductModel created = repository.create(p);
        if (created != null) createCount++;
        return created;
    }

    @Override
    public List<ProductModel> listAll() throws SQLException {
        return repository.findAll();
    }

    @Override
    public boolean updatePrice(int id, BigDecimal newPrice) throws SQLException {
        boolean ok = repository.updatePrice(id, newPrice);
        if (ok) updateCount++;
        return ok;
    }

    @Override
    public boolean updateStock(int id, int newStock) throws SQLException {
        boolean ok = repository.updateStock(id, newStock);
        if (ok) updateCount++;
        return ok;
    }

    @Override
    public boolean deleteProduct(int id) throws SQLException {
        boolean ok = repository.delete(id);
        if (ok) deleteCount++;
        return ok;
    }

    @Override
    public List<ProductModel> searchByName(String text) throws SQLException {
        return repository.searchByName(text);
    }

    @Override
    public ProductModel findById(int id) throws SQLException {
        return repository.findById(id);
    }

    @Override
    public int getCreateCount() { return createCount; }

    @Override
    public int getUpdateCount() { return updateCount; }

    @Override
    public int getDeleteCount() { return deleteCount; }
}
