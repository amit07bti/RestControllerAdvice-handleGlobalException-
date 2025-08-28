package com.edusol.service;

import com.edusol.entity.Product;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private  static  final List<Product> products= new ArrayList<>();

    @PostConstruct
    private  void  init(){
        Product product=new Product(1,"mobile",20000.0,2);
        this.products.add(product);
    }

   public   List<Product>  getProducts(){
        return this.products;
    }

    public Product  insertProducts(Product product) throws NullPointerException{
        if (product.getName()==null){
            throw new NullPointerException("product name can not be null");
        }
        this.products.add(product);
        return product;
    }

}
