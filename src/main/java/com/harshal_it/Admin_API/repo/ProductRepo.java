package com.harshal_it.Admin_API.repo;

import com.harshal_it.Admin_API.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    public List<Product> findByCategoryCategoryIdAndIsActive(Long categoryId, boolean isActive);
    public List<Product> findByNameContainingIgnoreCase(String productName);

}
