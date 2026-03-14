package ra.testMd03.repository;

import ra.testMd03.model.Categories;

import java.util.List;

public interface CategoriesRepository {
    List<Categories> findAll();
    List<Categories> findByPage(int page, int size);
    Categories findById(int catalogId);
    boolean save(Categories categories);
    boolean update(Categories categories);
    boolean deleteById(int catalogId);

}
