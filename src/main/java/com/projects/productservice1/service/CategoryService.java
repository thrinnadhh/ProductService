package com.projects.productservice1.service;

import com.projects.productservice1.dtos.CategoryRequestDTO;
import com.projects.productservice1.dtos.CategoryResponseDTO;
import com.projects.productservice1.models.Category;
import com.projects.productservice1.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO){
        Category category = new Category();
        category.setName(categoryRequestDTO.getCategoryName());
        categoryRepository.save(category);
        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
        categoryResponseDTO.setCategoryName(categoryRequestDTO.getCategoryName());
        return categoryResponseDTO;
    }
}
