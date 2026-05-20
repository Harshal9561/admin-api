package com.harshal_it.Admin_API.mapper;


import com.harshal_it.Admin_API.dto.OrderDto;
import com.harshal_it.Admin_API.entity.Order;
import org.modelmapper.ModelMapper;

public class OrderMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static OrderDto convertToDto(Order orderEntity) {
        return mapper.map(orderEntity, OrderDto.class);
    }

    public static Order convertToEntity(OrderDto orderDto) {
        return mapper.map(orderDto, Order.class);
    }
}