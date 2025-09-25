package com.DynamicQuery.demo.repository;

import com.DynamicQuery.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductRepo extends JpaRepository<Product,Long> , JpaSpecificationExecutor<Product> {
}
