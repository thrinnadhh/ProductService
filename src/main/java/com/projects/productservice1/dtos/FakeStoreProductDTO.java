package com.projects.productservice1.dtos;


import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class FakeStoreProductDTO implements Serializable {
    private Long id;
    private String title;
    private String description;
    private double price;
    private String category;
    private String image;
}
