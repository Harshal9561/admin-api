package com.harshal_it.Admin_API.mapper;

import com.harshal_it.Admin_API.dto.ProductCategoryDto;
import com.harshal_it.Admin_API.entity.ProductCategory;
import org.modelmapper.ModelMapper;

public class ProductCategoryMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static ProductCategoryDto convertToDto(ProductCategory categoryEntity) {
        return mapper.map(categoryEntity, ProductCategoryDto.class);
    }

    public static ProductCategory convertToEntity(ProductCategoryDto categoryDto) {
        return mapper.map(categoryDto, ProductCategory.class);
    }
}