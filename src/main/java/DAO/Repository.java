package DAO;

import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {
    T create(T t) throws SQLException;
    T findById(int id) throws SQLException;
    List<T> findAll() throws SQLException;
    T update(T t) throws SQLException;
    boolean delete(int id) throws SQLException;
}
