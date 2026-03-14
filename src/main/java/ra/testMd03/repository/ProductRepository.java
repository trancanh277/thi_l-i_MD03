package ra.testMd03.repository;

import ra.testMd03.model.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll();
    boolean save(Product product);
    Product findById(String productId);
    boolean update(Product product);
    boolean deleteById(String productId);
}
