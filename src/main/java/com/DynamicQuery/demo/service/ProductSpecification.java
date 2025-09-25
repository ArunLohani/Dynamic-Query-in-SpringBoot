package com.DynamicQuery.demo.service;

import com.DynamicQuery.demo.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> equalsBrand(String brand){

        return ((root, query, cb) ->

        {
            return cb.equal(root.get("brand"), brand);
        }

                );

    }

    public static Specification<Product> equalsCategory(String category){


        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("category"),category);
        }));


    }


    public static Specification<Product> greaterThanEqualsToPrice(int price){

        return (((root, query, criteriaBuilder) -> {

            return criteriaBuilder.greaterThanOrEqualTo(root.get("price"),price);

        }));


    }


    public static Specification<Product> lessThanEqualsToPrice(int price){

        return (((root, query, criteriaBuilder) ->
        {
            return criteriaBuilder.lessThanOrEqualTo(root.get("price"),price);
        }));


    }

    public static Specification<Product> searchBasedOnQuery(String field , String searchPattern){

        return (((root, query, criteriaBuilder) -> {

            return criteriaBuilder.like(criteriaBuilder.lower(root.get(field)),searchPattern);

        }));



    }


}
