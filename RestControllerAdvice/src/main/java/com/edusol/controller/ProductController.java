package com.edusol.controller;

import com.edusol.entity.Product;
import com.edusol.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductService productService;


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getProducts();


    }
    @PostMapping("/insert_product")
     public Product insertProduct(@RequestBody Product product) throws NullPointerException{
        return productService.insertProducts(product);

    }
}
