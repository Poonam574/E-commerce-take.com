package com.product_service.services;

import com.product_service.dto.CategoryDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {

    public List<CategoryDto> findall();
    public CategoryDto findByCategoryId(long id);
    public CategoryDto findByCatgoryName(String name);

}
