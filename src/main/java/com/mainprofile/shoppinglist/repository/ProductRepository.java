package com.mainprofile.shoppinglist.repository;

import com.mainprofile.shoppinglist.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {
}
