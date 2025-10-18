package model;

import java.math.BigDecimal;
import java.util.Objects;

public class ProductModel {
    private Integer id;
    private String name;
    private BigDecimal price;
    private int stock;

    public ProductModel() {}

    public ProductModel(Integer id, String name, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public ProductModel(String name, BigDecimal price, int stock) {
        this(null, name, price, stock);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Price: %s | Stock: %d",
                id, name, price.toPlainString(), stock);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductModel)) return false;
        ProductModel product = (ProductModel) o;
        return Objects.equals(id, product.id) &&
                Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
