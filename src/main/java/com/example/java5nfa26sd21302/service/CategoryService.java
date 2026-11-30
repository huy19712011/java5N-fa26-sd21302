package com.example.java5nfa26sd21302.service;

import com.example.java5nfa26sd21302.entity.Category;
import com.example.java5nfa26sd21302.repository.CategoryRepository;
import com.example.java5nfa26sd21302.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }
}
