package ra.testMd03.service;

import ra.testMd03.dto.ProductDTO;
import ra.testMd03.dto.ProductUpdateDTO;
import ra.testMd03.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    boolean add(ProductDTO productDTO);
    ProductUpdateDTO findById(String productId);
    boolean update(ProductUpdateDTO productUpdateDTO);
    boolean deleteById(String productId);
}
