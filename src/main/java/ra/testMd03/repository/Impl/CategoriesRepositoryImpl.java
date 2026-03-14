package ra.testMd03.repository.Impl;


import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ra.testMd03.model.Categories;
import ra.testMd03.repository.CategoriesRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CategoriesRepositoryImpl implements CategoriesRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Categories> findAll() {
        return entityManager.createQuery("from Categories c", Categories.class).getResultList();
    }

    @Override
    public List<Categories> findByPage(int page, int size) {
        String hql  = "from Categories c";
        TypedQuery<Categories> query = entityManager.createQuery(hql, Categories.class);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query.getResultList();
    }

    @Override
    public Categories findById(int catalogId) {
        return null;
    }


    @Override
    @Transactional
    public boolean save(Categories categories) {
        try{
            entityManager.persist(categories);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean update(Categories categories) {
        try{
            entityManager.merge(categories);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(int catalogId) {
        try {
            Categories catalog = findById(catalogId);
            entityManager.remove(catalog);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
