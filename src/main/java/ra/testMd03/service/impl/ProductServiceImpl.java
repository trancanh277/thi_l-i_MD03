package ra.testMd03.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.testMd03.dto.ProductDTO;
import ra.testMd03.dto.ProductUpdateDTO;
import ra.testMd03.model.Product;
import ra.testMd03.repository.ProductRepository;
import ra.testMd03.service.ProductService;
import ra.testMd03.service.UploadFileService;

import java.util.List;
@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    UploadFileService uploadFileService;
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public boolean add(ProductDTO productDTO) {
        String imageUrl = uploadFileService.uploadFile(productDTO.getImageFile());
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setProductId(productDTO.getProductId());
        product.setPrice(productDTO.getPrice());
        product.setAvatar(imageUrl);
        product.setCreated(productDTO.getCreated());
        product.setTitle(productDTO.getTitle());
        product.setCatalog(productDTO.getCatalog());
        return productRepository.save(product);
    }

    @Override
    public ProductUpdateDTO findById(String productId) {
        return null;
    }

    @Override
    public boolean update(ProductUpdateDTO productUpdateDTO) {
       Product product = new Product();
         product.setProductId(productUpdateDTO.getProductId());
        product.setProductName(productUpdateDTO.getProductName());
        product.setPrice(productUpdateDTO.getPrice());
        product.setTitle(productUpdateDTO.getTitle());
        product.setCatalog(productUpdateDTO.getCatalog());
        if (productUpdateDTO.getImageFile().isEmpty()) {
            product.setAvatar(productUpdateDTO.getImageUrloriginal());
        } else {
            String imageUrl = uploadFileService.uploadFile(productUpdateDTO.getImageFile());
            product.setAvatar(imageUrl);
        }
        return productRepository.update(product);
    }

    @Override
    public boolean deleteById(String productId) {
        return productRepository.deleteById(productId);
    }
}
