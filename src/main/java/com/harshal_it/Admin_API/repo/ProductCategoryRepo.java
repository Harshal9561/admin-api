package com.harshal_it.Admin_API.repo;

import com.harshal_it.Admin_API.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepo extends JpaRepository<ProductCategory,Long> {

    public ProductCategory findByCategoryNameIgnoreCase(String categoryName);
}
