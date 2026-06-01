package com.javatech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javatech.entiry.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
