package com.projects.productservice1.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product extends BaseClass{
    private String name;
    private String description;
    private double price;
    private int quantity;
    private String image;

//Product m:1 Category
    @ManyToOne
    private Category category;
}
