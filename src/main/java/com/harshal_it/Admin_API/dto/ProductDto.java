package com.harshal_it.Admin_API.dto;

import com.harshal_it.Admin_API.entity.ProductCategory;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProductDto {
    private Long productId;
    private String name;
    private String description;
    private String title;
    private BigDecimal unitPrice;
    private String imageUrl;
    private boolean isActive;
    private int unitInStock;
    private LocalDate createdOn;
    private  LocalDate modifiedOn;
    private ProductCategory category;
}
