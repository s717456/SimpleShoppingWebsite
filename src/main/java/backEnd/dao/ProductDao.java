package backEnd.dao;

import java.sql.SQLException;
import java.util.List;
import backEnd.entity.Product;

public interface ProductDao {
    List<Product> findAll() throws SQLException;
    Product findById(int id) throws SQLException;
}
