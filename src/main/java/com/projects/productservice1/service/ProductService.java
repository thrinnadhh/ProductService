package com.projects.productservice1.service;

import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.models.Product;

import java.util.List;

public interface ProductService {


    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO);
    ProductResponseDTO updateProduct(Long id,ProductRequestDTO productRequestDTO);
    ProductResponseDTO deleteProduct(Long id);
}
