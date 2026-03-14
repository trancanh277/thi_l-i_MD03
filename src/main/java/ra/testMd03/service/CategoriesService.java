package ra.testMd03.service;

import ra.testMd03.model.Categories;

import java.util.List;

public interface CategoriesService {
    List<Categories> findAll();
    List<Categories> findByPage(int page, int size);
    Categories findById(int catalogId);
    boolean create(Categories categories);
    boolean update(Categories categories);
    boolean delete(int catalogId);
}
