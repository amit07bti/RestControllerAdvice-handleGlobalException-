package com.edusol.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private  Integer id;
    private  String name;
    private  Double price;
    private  Integer qty;



}
