package com.harshal_it.Admin_API.mapper;

import com.harshal_it.Admin_API.dto.OrderItemDto;
import com.harshal_it.Admin_API.entity.OrderItem;
import org.modelmapper.ModelMapper;

public class OrderItemMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static OrderItemDto convertToDto(OrderItem orderItemEntity) {
        return mapper.map(orderItemEntity, OrderItemDto.class);
    }

    public static OrderItem convertToEntity(OrderItemDto orderItemDto) {
        return mapper.map(orderItemDto, OrderItem.class);
    }
}