package com.harshal_it.Admin_API.mapper;

import com.harshal_it.Admin_API.dto.ShippingDto;
import com.harshal_it.Admin_API.entity.Shipping;
import org.modelmapper.ModelMapper;

public class AddressMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static ShippingDto convertToDto(Shipping addrEntity) {
        return mapper.map(addrEntity, ShippingDto.class);
    }

    public static Shipping toEntity(ShippingDto addrDto) {
        return mapper.map(addrDto, Shipping.class);
    }
}
