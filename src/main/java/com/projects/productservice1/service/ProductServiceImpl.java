package com.projects.productservice1.service;

import com.projects.productservice1.Exceptions.ProductNotFoundException;
import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.mapper.ProductResponseDTOMapper;
import com.projects.productservice1.models.Product;
import com.projects.productservice1.repository.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("productServiceImpl")
@Primary
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductResponseDTOMapper productResponseDTOMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductResponseDTOMapper productResponseDTOMapper){
        this.productRepository = productRepository;
        this.productResponseDTOMapper = productResponseDTOMapper;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent()){
           ProductResponseDTO productResponse = productResponseDTOMapper.toResponseDto(product.get());
           return productResponse;
        }
        else{
            return null;
        }
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(productResponseDTOMapper::toResponseDto).toList();
//        return products.stream().map(patient->productResponseDTOMapper.toResponseDto(patient)).toList();
    }

    @Override
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        int quantity = productRequestDTO.getQuantity();
        Optional<Product> optionalProduct = productRepository.findByName(productRequestDTO.getName());
        Product product;
        if(optionalProduct.isPresent()){
            product = optionalProduct.get();
            product.setPrice(productRequestDTO.getPrice());
            product.setQuantity(productRequestDTO.getQuantity()+1);
            product.setImage(productRequestDTO.getImage());
            product.setCategory(productRepository.findById(productRequestDTO.getCategoryId()).orElse(null).getCategory());
            productRepository.save(product);
            return productResponseDTOMapper.toResponseDto(product); // best to return DTO
        }
        product = productResponseDTOMapper.toModel(productRequestDTO);
        productRepository.save(product);
        return productResponseDTOMapper.toResponseDto(product); // best to return DTO
    }

    @Override
    public ProductResponseDTO updateProduct(Long id,ProductRequestDTO productRequestDTO) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isPresent()){
            Product product = optionalProduct.get();
            product.setName(productRequestDTO.getName());
            product.setPrice(productRequestDTO.getPrice());
            product.setQuantity(productRequestDTO.getQuantity());
            product.setImage(productRequestDTO.getImage());
            product.setCategory(productRepository.findById(productRequestDTO.getCategoryId()).orElse(null).getCategory());
            productRepository.save(product);
            return productResponseDTOMapper.toResponseDto(product); // best to return DTO
        }
        else{
            throw new RuntimeException("Product not found with id: " + id);
        }
    }

    @Override
    public ProductResponseDTO deleteProduct(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isPresent()){
            Product product = optionalProduct.get();
            productRepository.delete(product);
            return productResponseDTOMapper.toResponseDto(product); // best to return DTO
        }
        else{
            throw new ProductNotFoundException("Product not found with id: " + id);
        }
    }
}
