package com.projects.productservice1.mapper;

import com.projects.productservice1.dtos.FakeStoreProductDTO;
import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.models.Product;
import com.projects.productservice1.repository.ProductRepository;
import org.springframework.stereotype.Component;

@Component
public class ProductResponseDTOMapper {
    private final ProductRepository productRepository;
    public ProductResponseDTOMapper(ProductRepository productRespository){
        this.productRepository = productRespository;
    }
    public ProductResponseDTO toResponseDto(Product product){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setName(product.getName());
        productResponseDTO.setImage(product.getImage());
        productResponseDTO.setPrice(product.getPrice());
        return productResponseDTO;
    }

    public ProductRequestDTO toRequestDto(Product product){
        ProductRequestDTO productRequestDTO = new ProductRequestDTO();
        productRequestDTO.setName(product.getName());
        productRequestDTO.setDescription(product.getDescription());
        productRequestDTO.setPrice(product.getPrice());
        productRequestDTO.setQuantity(product.getQuantity());
        productRequestDTO.setImage(product.getImage());
        productRequestDTO.setCategoryId(product.getCategory().getId());
        return productRequestDTO;
    }

    public Product toModel(ProductRequestDTO productRequestDTO){
        Product product = new Product();
        product.setName(productRequestDTO.getName());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setQuantity(productRequestDTO.getQuantity());
        product.setImage(productRequestDTO.getImage());
        product.setCategory(productRepository.findById(productRequestDTO.getCategoryId()).orElse(null).getCategory());
        return product;
    }

    public ProductResponseDTO toProductResponseDTO(FakeStoreProductDTO fakeStoreProductDTO){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setName(fakeStoreProductDTO.getTitle());
        productResponseDTO.setImage(fakeStoreProductDTO.getImage());
        productResponseDTO.setPrice(fakeStoreProductDTO.getPrice());
        return productResponseDTO;
    }
}
