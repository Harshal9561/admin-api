package com.harshal_it.Admin_API.serviceImpl;

import com.harshal_it.Admin_API.dto.ProductCategoryDto;
import com.harshal_it.Admin_API.entity.ProductCategory;
import com.harshal_it.Admin_API.mapper.ProductCategoryMapper;
import com.harshal_it.Admin_API.repo.ProductCategoryRepo;
import com.harshal_it.Admin_API.service.ProductCategoryService;
import com.harshal_it.Admin_API.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryRepo categoryRepo;

    @Override
    public ProductCategoryDto createCategory(ProductCategoryDto categoryDto) {
        ProductCategory byCategoryNameIgnoreCase = categoryRepo.findByCategoryNameIgnoreCase(categoryDto.getCategoryName());
        if (byCategoryNameIgnoreCase != null) {
            throw new RuntimeException("Duplicate Category Found");
        }
        ProductCategory productCategoryEntity = ProductCategoryMapper.convertToEntity(categoryDto);
        productCategoryEntity.setActive(true);
        categoryRepo.save(productCategoryEntity);
        return ProductCategoryMapper.convertToDto(productCategoryEntity);
    }

    @Override
    public ProductCategoryDto updateCategory(Integer categoryId, ProductCategoryDto categoryDto) {
        return null;
    }

    @Override
    public ProductCategoryDto getCategoryById(Integer categoryId) {
        return null;
    }

    @Override
    public List<ProductCategoryDto> getAllCategories() {
        return List.of();
    }

    @Override
    public ProductCategoryDto deleteCategory(Integer categoryId) {
        return null;
    }
}
