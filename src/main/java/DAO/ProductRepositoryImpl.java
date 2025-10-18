package dao;

import DAO.Repository;
import model.ProductModel;
import util.ConnectionFactory;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements Repository<ProductModel> {

    private static final String INSERT_SQL =
            "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";
    private static final String SELECT_BY_ID =
            "SELECT id, name, price, stock FROM products WHERE id = ?";
    private static final String SELECT_ALL =
            "SELECT id, name, price, stock FROM products ORDER BY id";
    private static final String UPDATE_SQL =
            "UPDATE products SET name = ?, price = ?, stock = ? WHERE id = ?";
    private static final String UPDATE_PRICE =
            "UPDATE products SET price = ? WHERE id = ?";
    private static final String UPDATE_STOCK =
            "UPDATE products SET stock = ? WHERE id = ?";
    private static final String DELETE_SQL =
            "DELETE FROM products WHERE id = ?";
    private static final String SEARCH_BY_NAME =
            "SELECT id, name, price, stock FROM products WHERE name LIKE ? ORDER BY id";

    @Override
    public ProductModel create(ProductModel product) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getName());
            ps.setBigDecimal(2, product.getPrice());
            ps.setInt(3, product.getStock());
            int affected = ps.executeUpdate();
            if (affected == 0) return null;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    product.setId(keys.getInt(1));
                }
            }
            return product;
        }
    }

    @Override
    public ProductModel findById(int id) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
                return null;
            }
        }
    }

    @Override
    public List<ProductModel> findAll() throws SQLException {
        List<ProductModel> list = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public ProductModel update(ProductModel product) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, product.getName());
            ps.setBigDecimal(2, product.getPrice());
            ps.setInt(3, product.getStock());
            ps.setInt(4, product.getId());
            int affected = ps.executeUpdate();
            return affected > 0 ? product : null;
        }
    }

    public boolean updatePrice(int id, BigDecimal newPrice) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_PRICE)) {
            ps.setBigDecimal(1, newPrice);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStock(int id, int newStock) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_STOCK)) {
            ps.setInt(1, newStock);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<ProductModel> searchByName(String text) throws SQLException {
        List<ProductModel> list = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH_BY_NAME)) {
            ps.setString(1, "%" + text + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    private ProductModel mapRow(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        BigDecimal price = rs.getBigDecimal("price");
        int stock = rs.getInt("stock");
        return new ProductModel(id, name, price, stock);
    }
}
