package com.harshal_it.Admin_API.service;

import com.harshal_it.Admin_API.dto.ProductDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {

    public ProductDto createProduct(Long categoryId, ProductDto productDto, MultipartFile productImage) throws IOException;

    public ProductDto updateProduct(Long productId, ProductDto productDto, MultipartFile productImage) throws IOException;

    public ProductDto deleteProduct(Long productId);

    public ProductDto getProduct(Long productId);

    public List<ProductDto> getProductsByCategory(Long categoryId);
}
