package com.fadhillah.ecommerce.controller;

import com.fadhillah.ecommerce.dto.CategoryRequest;
import com.fadhillah.ecommerce.dto.CategoryResponse;
import com.fadhillah.ecommerce.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(
            CategoryService categoryService
    ) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponse createCategory(
            @RequestBody CategoryRequest request
    ) {

        return categoryService.createCategory(request);
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories() {

        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(
            @PathVariable Long id
    ) {

        return categoryService.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryRequest request
    ) {

        return categoryService.updateCategory(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    public String deleteCategory(
            @PathVariable Long id
    ) {

        categoryService.deleteCategory(id);

        return "Category deleted successfully";
    }
}