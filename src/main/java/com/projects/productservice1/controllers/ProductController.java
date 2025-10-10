package com.projects.productservice1.controllers;

import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.models.Product;
import com.projects.productservice1.service.ProductService;
import com.projects.productservice1.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@Qualifier("fakeStoreProductService")
public class ProductController {
    private final ProductService productService;
//    By default Spring uses the class name with the first letter in lowercase as the bean name
//    So here we have to use @Qualifier to specify which implementation of ProductService we want
    public ProductController(@Qualifier("productServiceImpl") ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id){
        ProductResponseDTO product = productService.getProductById(id);
        if(product!=null){
            return ResponseEntity.ok(product);
        }
        else{
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping("/CreateProduct")
    public ResponseEntity<ProductResponseDTO> saveProduct(@RequestBody ProductRequestDTO productRequestDTO){
        ProductResponseDTO product = productService.saveProduct(productRequestDTO);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/UpdateProduct/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id,@RequestBody ProductRequestDTO productRequestDTO){
        ProductResponseDTO product = productService.updateProduct(id,productRequestDTO);
        if(product!=null){
            return ResponseEntity.ok(product);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/products/{id}")
    public ResponseEntity<ProductResponseDTO> deleteProduct(@PathVariable Long id){
        ProductResponseDTO product = productService.deleteProduct(id);
        if(product!=null){
            return ResponseEntity.ok(product);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/products")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts(){
        List<ProductResponseDTO> products = productService.getAllProducts();
        if(products.isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(products);
        }

    }

}
