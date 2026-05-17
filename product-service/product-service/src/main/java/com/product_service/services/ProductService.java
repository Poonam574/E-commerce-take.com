package com.product_service.services;

import com.product_service.dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> serachProducts(String keyword);


}
