package com.example.product11.service;

import com.example.product11.data.Product;
import com.example.product11.data.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    public List<Product> getAllProducts() {

        return productRepo.findAll();
    }

    public List<Product> searchProduct(String name) {
        return productRepo.findByNames(name);
    }



    public Product createProduct(Product exp){

        return productRepo.save(exp);
    }

    public Product updateProduct(Product exp) {
        return productRepo.save(exp);
    }

    public void deleteProductById(int id) {
        productRepo.deleteById(id);
    }


    public Product getProductById(int id) {
        Optional<Product> product = productRepo.findById(id);
        return product.orElse(null);
    }



}
