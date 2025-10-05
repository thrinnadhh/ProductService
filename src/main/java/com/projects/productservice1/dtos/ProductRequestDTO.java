package com.projects.productservice1.dtos;

import com.projects.productservice1.models.Category;
import com.projects.productservice1.models.Product;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDTO {
    private String name;
    private String description;
    private double price;
    private int quantity;
    private String image;
    private Long categoryId;
}
