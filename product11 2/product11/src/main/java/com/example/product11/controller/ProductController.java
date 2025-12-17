package com.example.product11.controller;


import com.example.product11.data.Product;
import com.example.product11.service.ProductService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping(path = "/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping(path = "/products", params = {"name"})
    public List<Product> searchProduct(@RequestParam String name) {
        return productService.searchProduct(name);
    }


    @PostMapping(path = "/products")
    public Product createProduct(@RequestBody Product exp){
        return  productService.createProduct(exp);
    }

    @PutMapping(path = "/products")
    public Product updateProduct(@RequestBody Product exp) {
        return productService.updateProduct(exp);
    }

    @DeleteMapping(path = "/products/{id}")
    public void deleteProduct(@PathVariable int id) {
        productService.deleteProductById(id);
    }


    @GetMapping(path = "/products/{id}")
    public Product getProductById (@PathVariable int id){
        return productService.getProductById(id);
    }



}