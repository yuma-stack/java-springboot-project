package com.setecsu54.su54projectposapi.services;

import com.setecsu54.su54projectposapi.exceptions.MyResourceNotFoundException;
import com.setecsu54.su54projectposapi.models.Category;
import com.setecsu54.su54projectposapi.repositories.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    final private CategoryRepository categoryRepository;
    public  CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Async
    public List<Category> getCategoryAll()
    {
        var categories=this.categoryRepository.findAll();
        return categories;
    }
    @Transactional
    @Async
    public Category createCategory(Category category) {
        this.categoryRepository.save(category);
        return category;
    }
    @Async
    public Category findCategoryById(int id) {
        var category=this.categoryRepository.findCategoryById(id);
        if(category==null){
            throw new MyResourceNotFoundException("Category not found with id "+id);
        }
        return category;
    }

    public List<Category> findByNameContainingIgnoreCase(String name) {
        var categories=this.categoryRepository.findByNameContainingIgnoreCase(name);
        return categories;
    }
    @Transactional
    @Async
    public void deleteById(int id) {
        this.findCategoryById(id);
        this.categoryRepository.deleteById(id);
    }
    @Transactional
    @Async
    public void updateById(int id, Category category) {
        var category1=this.findCategoryById(id);
        category1.setName(category.getName());
        this.categoryRepository.save(category1);
    }
    @Async
    public List<Category> paginated(int page, int size) {
        var pagble= PageRequest.of(page,size);
        var categories=this.categoryRepository.findAll(pagble);
        return categories.getContent();
    }

    public List<Category> findByName(String name, int page, int size) {
        var pageble= PageRequest.of(page,size);
        var category=this.categoryRepository
                .findByNameContainingIgnoreCase(name,pageble);
        return category.getContent();
    }
}
