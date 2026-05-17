package com.product_service.services;

import com.product_service.dto.CategoryDto;
import com.product_service.entity.Category;
import com.product_service.mapper.CategoryMapper;
import com.product_service.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    private CategoryRepository categoryRepository;

    @Override
    public List<CategoryDto> findall() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryDto> dtoList = new ArrayList<>();
        for (Category c: categories){
            CategoryDto categoryDto = CategoryMapper.converCategoryDto(c);
            dtoList.add(categoryDto);
        }
        return dtoList;
    }

    @Override
    public CategoryDto findByCategoryId(long id) {
        return null;
    }

    @Override
    public CategoryDto findByCatgoryName(String name) {
        return null;
    }
}
