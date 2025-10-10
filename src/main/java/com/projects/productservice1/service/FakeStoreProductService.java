package com.projects.productservice1.service;

import com.projects.productservice1.Exceptions.FakeStoreProductNotFoundException;
import com.projects.productservice1.dtos.FakeStoreProductDTO;
import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.mapper.ProductResponseDTOMapper;
import com.projects.productservice1.repository.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service("fakeStoreProductService")
@Primary
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate;
    private final ProductResponseDTOMapper productResponseDTOMapper;

    public FakeStoreProductService(RestTemplate restTemplate, ProductResponseDTOMapper productResponseDTOMapper){
        this.productResponseDTOMapper = productResponseDTOMapper;
        this.restTemplate = restTemplate;
    }
    private final String url = "https://fakestoreapi.com/products";
    @Override
    public ProductResponseDTO getProductById(Long id) {
        FakeStoreProductDTO product = restTemplate.getForObject(url+"/"+id,FakeStoreProductDTO.class);
        if(product!=null){
            return productResponseDTOMapper.toProductResponseDTO(product);
        }
        else{
            throw new FakeStoreProductNotFoundException("Product not found with id: " + id);
        }
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        FakeStoreProductDTO[] products = restTemplate.getForObject(url,FakeStoreProductDTO[].class);
        if(products==null){
            throw new FakeStoreProductNotFoundException("No products found");
        }
//        Traditional way
//        List<ProductResponseDTO> productsList = new ArrayList<>();
//        for(FakeStoreProductDTO product: products){
//            productsList.add(productResponseDTOMapper.toProductResponseDTO(product));
//        }
//        return productsList;
//        lambda expression way
        return Arrays.stream(products).map(productResponseDTOMapper::toProductResponseDTO).toList();
    }

    @Override
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        FakeStoreProductDTO product = restTemplate.postForObject(url,productRequestDTO,FakeStoreProductDTO.class);
        return productResponseDTOMapper.toProductResponseDTO(product);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {
        FakeStoreProductDTO product = restTemplate.getForObject(url+"/"+id,FakeStoreProductDTO.class);
        if(product!=null){
            restTemplate.put(url+"/"+id,productRequestDTO);
            FakeStoreProductDTO updatedProduct = restTemplate.getForObject(url+"/"+id,FakeStoreProductDTO.class);
            return productResponseDTOMapper.toProductResponseDTO(updatedProduct);
        }
        else{
            throw new FakeStoreProductNotFoundException("Product not found with id: " + id);
        }
    }

    @Override
    public ProductResponseDTO deleteProduct(Long id) {
        FakeStoreProductDTO product = restTemplate.getForObject(url+"/"+id,FakeStoreProductDTO.class);
        if(product!=null){
            restTemplate.delete(url+"/"+id);
            return productResponseDTOMapper.toProductResponseDTO(product);
        }
        else{
            throw new FakeStoreProductNotFoundException("Product not found with id: " + id);
        }
    }
}
