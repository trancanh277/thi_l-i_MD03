package ra.testMd03.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.testMd03.model.Categories;
import ra.testMd03.repository.CategoriesRepository;
import ra.testMd03.service.CategoriesService;

import java.util.List;
@Service
public class CategoriesServiceImpl implements CategoriesService {
    @Autowired
    private CategoriesRepository categoriesRepository;

    @Override
    public List<Categories> findAll() {
        return categoriesRepository.findAll();
    }

    @Override
    public List<Categories> findByPage(int page, int size) {
        return categoriesRepository.findByPage(page, size);
    }

    @Override
    public Categories findById(int catalogId) {
        return categoriesRepository.findById(catalogId);
    }

    @Override
    public boolean create(Categories categories) {
        return categoriesRepository.save(categories);
    }

    @Override
    public boolean update(Categories categories) {
        return categoriesRepository.update(categories);
    }

    @Override
    public boolean delete(int catalogId) {
        return categoriesRepository.deleteById(catalogId);
    }


}
