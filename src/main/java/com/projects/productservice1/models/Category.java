package com.projects.productservice1.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Category extends BaseClass {
    private String name;

//    Category 1:m Product
    @OneToMany(mappedBy = "category",cascade = CascadeType.REMOVE)
    private List<Product> products = new ArrayList<>();
}
