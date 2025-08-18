package com.data.service;

import com.data.entity.Product;
import com.data.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    public List<Product> getProductByCategory(int categoryId) {

        return productRepository.findByCategoryId(categoryId);
    }

    public Optional<Product> getProductById(int id){

        return productRepository.findById(id);
    }

    public List<Product> searchProduct(String keyworld){

        return productRepository.searchByName(keyworld);
    }

    public Product saveProduct(Product product){

        return productRepository.save(product);
    }
    public void deleteProduct(int id){

        productRepository.deleteById(id);
    }
}