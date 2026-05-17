package com.product_service.controller;

import com.product_service.dto.ApiResponse;
import com.product_service.dto.CategoryDto;
import com.product_service.dto.ProductDto;
import com.product_service.services.CategoryService;
import com.product_service.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public ProductController(CategoryService categoryService,
                             ProductService productService) {

        this.categoryService = categoryService;
        this.productService = productService;
    }

    // Get All Categories
    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getCategories() {

        List<CategoryDto> categoryDtos = categoryService.findall();

        ApiResponse<List<CategoryDto>> response = new ApiResponse<>();

        if (categoryDtos != null && !categoryDtos.isEmpty()) {

            response.setMessage("All categories data fetched");
            response.setStatus(200);
            response.setData(categoryDtos);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        response.setMessage("No categories data found");
        response.setStatus(404);
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Create Product
    @PostMapping("/adding")
    public ResponseEntity<String> create() {

        return new ResponseEntity<>("Product Created", HttpStatus.CREATED);
    }

    // Search Products
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductDto>>> searchProducts(
            @RequestParam String keyword) {

        List<ProductDto> productDtos =
                productService.serachProducts(keyword);

        ApiResponse<List<ProductDto>> response = new ApiResponse<>();

        if (productDtos != null && !productDtos.isEmpty()) {

            response.setMessage("Products fetched successfully");
            response.setStatus(200);
            response.setData(productDtos);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        response.setMessage("No products found");
        response.setStatus(404);
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}