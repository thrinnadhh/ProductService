package com.projects.productservice1.dtos;

import com.projects.productservice1.models.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CategoryResponseDTO {
    private String categoryName;
    private List<Product> products;
}
