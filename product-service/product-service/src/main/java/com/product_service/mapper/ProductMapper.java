package com.product_service.mapper;

import com.product_service.dto.ProductDto;
import com.product_service.dto.SubCategoryDto;
import com.product_service.entity.Product;
import org.modelmapper.ModelMapper;

public class ProductMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static ProductDto converProductDto(Product product){

        ProductDto dto = mapper.map(product, ProductDto.class);

        // manual subcategory mapping
        if(product.getSubCategory() != null){

            SubCategoryDto subCategoryDto = new SubCategoryDto();

            subCategoryDto.setId(product.getSubCategory().getId());
            subCategoryDto.setName(product.getSubCategory().getName());

            dto.setSubCategoryDto(subCategoryDto);
            System.out.println(product.getBrands().size());
        }


        return dto;
    }

}