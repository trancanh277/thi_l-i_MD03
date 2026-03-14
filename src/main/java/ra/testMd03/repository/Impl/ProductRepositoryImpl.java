package ra.testMd03.repository.Impl;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ra.testMd03.model.Product;
import ra.testMd03.repository.ProductRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class ProductRepositoryImpl implements ProductRepository {
    @PersistenceContext
        private EntityManager entityManager;
    @Override
    public List<Product> findAll(){
        return entityManager.createQuery("from Product", Product.class).getResultList();

    }

    @Override
    @Transactional
    public boolean save(Product product) {
        try{
            entityManager.persist(product);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Product findById(String productId) {
        return entityManager.createQuery("from Product where productId = :id", Product.class)
                .setParameter("id", Long.parseLong(productId))
                .getSingleResult();
    }

    @Override
    public boolean update(Product product) {
        try{
            entityManager.merge(product);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    @Override
    @Transactional
    public boolean deleteById(String productId) {
        try{
            Product product = findById(productId);
            if (product != null) {
                entityManager.remove(product);
                return true;
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
