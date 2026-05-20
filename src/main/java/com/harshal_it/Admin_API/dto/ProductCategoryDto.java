package com.harshal_it.Admin_API.dto;

import lombok.Data;

@Data
public class ProductCategoryDto {
    private Long categoryId;
    private String categoryName;
    private boolean isActive;
}
