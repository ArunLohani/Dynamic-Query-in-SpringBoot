package com.DynamicQuery.demo.controller;

import com.DynamicQuery.demo.entity.Product;
import com.DynamicQuery.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class ProductController {

    private final ProductService service;


    @GetMapping(value = {"/products"})
    public List<Product> fetchAllProducts(@RequestParam(defaultValue = "1") int page , @RequestParam(defaultValue = "10") int limit ){

        return service.fetchAllProducts(page ,limit);



    }

    @PostMapping("/")
    public Product saveProduct(@RequestBody Product product){

        return service.saveProduct(product);


    }

    @GetMapping("/products/filter")
    public List<Product> fetchFilteredProducts(@RequestParam(defaultValue = "") String brand ,
                                                @RequestParam(defaultValue = "") String category,
                                                @RequestParam(defaultValue = "0")int minPrice,
                                                @RequestParam(defaultValue = "999") int maxPrice

                                                ){

        return service.fetchFilteredProducts(brand,category,minPrice,maxPrice);



    }


    @GetMapping("/products/search")

    public List<Product> fetchSearchedProducts(@RequestParam(defaultValue = "") String q
    ){

        return service.fetchSearchedProducts(q);



    }
}
