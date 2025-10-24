package com.projects.productservice1.service;

import com.projects.productservice1.Exceptions.FakeStoreProductNotFoundException;
import com.projects.productservice1.dtos.FakeStoreProductDTO;
import com.projects.productservice1.dtos.ProductRequestDTO;
import com.projects.productservice1.dtos.ProductResponseDTO;
import com.projects.productservice1.mapper.ProductResponseDTOMapper;
import com.projects.productservice1.models.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service("fakeStoreProductService")
@Primary
public class FakeStoreProductService implements ProductService{

    private final RedisTemplate<Object, Object> redisTemplate;
    private RestTemplate restTemplate;
    private final ProductResponseDTOMapper productResponseDTOMapper;

    public FakeStoreProductService(RestTemplate restTemplate, ProductResponseDTOMapper productResponseDTOMapper, RedisTemplate<Object, Object> redisTemplate){
        this.productResponseDTOMapper = productResponseDTOMapper;
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
    }
    private final String url = "https://fakestoreapi.com/products";
    @Override
    public ProductResponseDTO getProductById(Long id) {
        log.info("Getting product from redis"+id);
        FakeStoreProductDTO product = (FakeStoreProductDTO) redisTemplate.opsForHash().get("PRODUCTS","PRODUCTS_"+id);

        if(product!=null){
            log.info("Product found in redis"+id);
            return productResponseDTOMapper.toProductResponseDTO(product);
        }
        product = restTemplate.getForObject(url+"/"+id,FakeStoreProductDTO.class);

        if(product!=null){
            log.info("Product found in fake store");
            redisTemplate.opsForHash().put("PRODUCTS","PRODUCTS_"+id,product);
            log.info("Product added to redis"+id);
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
