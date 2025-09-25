package com.DynamicQuery.demo.service;


import com.DynamicQuery.demo.entity.Product;
import com.DynamicQuery.demo.repository.ProductRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepo repo;



    @PersistenceContext
    private EntityManager entityManager;

    // Without JpaSpecificationExecutor -> Code Duplicity and Code Boilerplate

//    public List<Product> fetchAllProducts(int page , int limit) {
//        int offset = (page -1 ) * limit;
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//
//        CriteriaQuery<Product> criteriaQuery = cb.createQuery(Product.class);
//
//        Root<Product> productRoot = criteriaQuery.from(Product.class);
//
//        criteriaQuery.select(productRoot);
//
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        typedQuery.setFirstResult(offset);
//        typedQuery.setMaxResults(limit);
//
//
//        return typedQuery.getResultList();
//
//    }
//
//    public Product saveProduct(Product product){
//
//        return repo.save(product);
//
//
//    }
//
//    public List<Product> fetchFilteredProducts(String brand, String category, int minPrice, int maxPrice) {
//
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//        CriteriaQuery<Product>criteriaQuery = cb.createQuery(Product.class);
//        Root<Product>productRoot = criteriaQuery.from(Product.class);
//
//        List<Predicate> predicates = new ArrayList<>();
//
//        if(brand != null && !brand.isEmpty()){
//
//            predicates.add(cb.equal(productRoot.get("brand"),brand));
//
//        }
//        if(category != null && !category.isEmpty()){
//
//            predicates.add(cb.equal(productRoot.get("category"),category));
//
//        }
//
//     predicates.add(cb.greaterThanOrEqualTo(productRoot.get("price"),minPrice));
//
//        predicates.add(cb.lessThanOrEqualTo(productRoot.get("price"),maxPrice));
//
//
//
//
//        criteriaQuery.where(cb.and(predicates.toArray(new Predicate[0])));
//
//
//
//
//
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        return typedQuery.getResultList();
//
//
//    }
//
//    public List<Product> fetchSearchedProducts(String q) {
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//        CriteriaQuery<Product> criteriaQuery = cb.createQuery(Product.class);
//        Root<Product> productRoot = criteriaQuery.from(Product.class);
//        System.out.println(q);
//        if (q != null && !q.trim().isEmpty()) {
//            List<Predicate> predicates = new ArrayList<>();
//            String searchPattern = "%" + q.toLowerCase() + "%";
//
//            predicates.add(cb.like(cb.lower(productRoot.get("brand")), searchPattern));
//            predicates.add(cb.like(cb.lower(productRoot.get("category")), searchPattern));
//            predicates.add(cb.like(cb.lower(productRoot.get("name")), searchPattern));
//            predicates.add(cb.like(cb.lower(productRoot.get("description")), searchPattern));
//
//            criteriaQuery.where(cb.or(predicates.toArray(new Predicate[0])));
//            System.out.println(predicates);
//        }
//        System.out.println(criteriaQuery.getOrderList());
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        System.out.println("typed "+typedQuery);
//        System.out.println( typedQuery.getResultList());
//        return typedQuery.getResultList();
//    }



    // Using specification
//
//    public List<Product> fetchAllProducts(int page , int limit) {
//        int offset = (page -1 ) * limit;
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//
//        CriteriaQuery<Product> criteriaQuery = cb.createQuery(Product.class);
//
//        Root<Product> productRoot = criteriaQuery.from(Product.class);
//
//        criteriaQuery.select(productRoot);
//
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        typedQuery.setFirstResult(offset);
//        typedQuery.setMaxResults(limit);
//
//
//        return typedQuery.getResultList();
//
//    }
//
//    public Product saveProduct(Product product){
//
//        return repo.save(product);
//
//
//    }
//
//    public List<Product> fetchFilteredProducts(String brand, String category, int minPrice, int maxPrice) {
//
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//        CriteriaQuery<Product>criteriaQuery = cb.createQuery(Product.class);
//        Root<Product>productRoot = criteriaQuery.from(Product.class);
//
//        List<Predicate> predicates = new ArrayList<>();
//
//        if(brand != null && !brand.isEmpty()){
//
//
//            Specification<Product> specification = ProductSpecification.equalsBrand(brand);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//
//        }
//        if(category != null && !category.isEmpty()){
//
//
//
//            Specification<Product> specification = ProductSpecification.equalsCategory(category);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//
//        }
//
//
//        Specification<Product> specification = ProductSpecification.greaterThanEqualsToPrice(minPrice);
//        predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//        specification = ProductSpecification.lessThanEqualsToPrice(maxPrice);
//        predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//
//
//
//
//        criteriaQuery.where(cb.and(predicates.toArray(new Predicate[0])));
//
//
//
//
//
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        return typedQuery.getResultList();
//
//
//    }
//
//    public List<Product> fetchSearchedProducts(String q) {
//        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//        CriteriaQuery<Product> criteriaQuery = cb.createQuery(Product.class);
//        Root<Product> productRoot = criteriaQuery.from(Product.class);
//        System.out.println(q);
//        if (q != null && !q.trim().isEmpty()) {
//            List<Predicate> predicates = new ArrayList<>();
//            String searchPattern = "%" + q.toLowerCase() + "%";
//            Specification<Product> specification = ProductSpecification.searchBasedOnQuery("brand",searchPattern);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//            specification = ProductSpecification.searchBasedOnQuery("category",searchPattern);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//            specification = ProductSpecification.searchBasedOnQuery("name",searchPattern);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//            specification = ProductSpecification.searchBasedOnQuery("description",searchPattern);
//            predicates.add(specification.toPredicate(productRoot,criteriaQuery,cb));
//
//            criteriaQuery.where(cb.or(predicates.toArray(new Predicate[0])));
//            System.out.println(predicates);
//        }
//        System.out.println(criteriaQuery.getOrderList());
//        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
//        System.out.println("typed "+typedQuery);
//        System.out.println( typedQuery.getResultList());
//        return typedQuery.getResultList();
//    }





    // Using SpecificationExecutor
    public List<Product> fetchAllProducts(int page , int limit) {
        int offset = (page -1 ) * limit;
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        CriteriaQuery<Product> criteriaQuery = cb.createQuery(Product.class);

        Root<Product> productRoot = criteriaQuery.from(Product.class);

        criteriaQuery.select(productRoot);

        TypedQuery<Product> typedQuery = entityManager.createQuery(criteriaQuery);
        typedQuery.setFirstResult(offset);
        typedQuery.setMaxResults(limit);


        return typedQuery.getResultList();

    }

    public Product saveProduct(Product product){

        return repo.save(product);


    }

    public List<Product> fetchFilteredProducts(String brand, String category, int minPrice, int maxPrice) {
        Specification<Product> result = Specification.unrestricted();


        if (brand != null && !brand.isEmpty()) {
            result = result.and(ProductSpecification.equalsBrand(brand));
        }
        if (category != null && !category.isEmpty()) {
            result = result.and(ProductSpecification.equalsCategory(category));
        }

        if (minPrice >= 0) {
            result = result.and(ProductSpecification.greaterThanEqualsToPrice(minPrice));
        }
        if (maxPrice > 0) {
            result = result.and(ProductSpecification.lessThanEqualsToPrice(maxPrice));
        }

        return repo.findAll(result);
    }


    public List<Product> fetchSearchedProducts(String q) {

        if (q == null || q.trim().isEmpty()) {
        return Collections.emptyList();
    }

            String searchPattern = "%" + q.toLowerCase() + "%";



        Specification<Product> result = Specification.where(ProductSpecification.searchBasedOnQuery("brand",searchPattern))
                .or(ProductSpecification.searchBasedOnQuery("category",searchPattern))
                        .or(ProductSpecification.searchBasedOnQuery("name",searchPattern))
                                .or(ProductSpecification.searchBasedOnQuery("description",searchPattern));

        return repo.findAll(result);

    }


}
