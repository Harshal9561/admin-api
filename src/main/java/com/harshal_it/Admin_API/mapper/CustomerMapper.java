package com.harshal_it.Admin_API.mapper;

import com.harshal_it.Admin_API.dto.CustomerDto;
import com.harshal_it.Admin_API.entity.Customer;

import org.modelmapper.ModelMapper;

public class CustomerMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static CustomerDto convertToDto(Customer customerEntity) {
        return mapper.map(customerEntity, CustomerDto.class);
    }

    public static Customer convertToEntity(CustomerDto customerDto) {
        return mapper.map(customerDto, Customer.class);
    }
}
