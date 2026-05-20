package com.harshal_it.Admin_API.dto;

import com.harshal_it.Admin_API.entity.Order;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class OrderItemDto {

    private Integer itemId;
    private String imageUrl;
    private Integer quantity;
    private Double unitPrice;
    private String productName;
    private Order order;
}
