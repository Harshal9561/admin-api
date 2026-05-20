package com.harshal_it.Admin_API.mapper;

import com.harshal_it.Admin_API.dto.ProductDto;
import com.harshal_it.Admin_API.entity.Product;
import org.apache.catalina.mapper.Mapper;
import org.modelmapper.ModelMapper;

public class ProductMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static ProductDto convertToDto(Product product){
        return mapper.map(product,ProductDto.class);
    }

    public static Product convertToEntity(ProductDto product){
        return mapper.map(product,Product.class);
    }
}
