package com.setecsu54.su54projectposapi.repositories;

import com.setecsu54.su54projectposapi.models.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Locale;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    Category findCategoryById(int id);

    List<Category> findByNameContainingIgnoreCase(String name);

    Page<Category> findByNameContainingIgnoreCase(String name, PageRequest pageble);
}
