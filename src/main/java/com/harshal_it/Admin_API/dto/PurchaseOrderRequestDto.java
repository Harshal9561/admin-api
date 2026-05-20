package com.harshal_it.Admin_API.dto;

import lombok.Data;

import java.util.List;
@Data
public class PurchaseOrderRequestDto {
    private CustomerDto customerDto;
    private ShippingDto addressDto;
    private OrderDto orderDto;
    private List<OrderItemDto> orderItemDtoList;
}
