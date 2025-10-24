package com.projects.productservice1.controllers;


import com.projects.productservice1.dtos.CategoryRequestDTO;
import com.projects.productservice1.dtos.CategoryResponseDTO;
import com.projects.productservice1.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    public CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO){
        CategoryResponseDTO categoryResponseDTO = categoryService.createCategory(categoryRequestDTO);
        return  categoryResponseDTO;
    }

}
