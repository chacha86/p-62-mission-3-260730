package com.mysite.sbb.category.service;

import com.mysite.sbb.DataNotFoundException;
import com.mysite.sbb.category.entity.Category;
import com.mysite.sbb.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category getCategory(String name) {
        return this.categoryRepository.findByName(name)
                .orElseThrow(() -> new DataNotFoundException("category not found"));
    }

    public List<Category> getList() {
        return this.categoryRepository.findAll();
    }

    public Category create(String name, String title) {
        Category c = new Category();
        c.setName(name);
        c.setTitle(title);
        return this.categoryRepository.save(c);
    }
}