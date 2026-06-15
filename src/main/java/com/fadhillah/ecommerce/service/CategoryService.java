package com.fadhillah.ecommerce.service;

import com.fadhillah.ecommerce.dto.CategoryRequest;
import com.fadhillah.ecommerce.dto.CategoryResponse;
import com.fadhillah.ecommerce.entity.Category;
import com.fadhillah.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(
            CategoryRepository categoryRepository
    ) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse createCategory(
            CategoryRequest request
    ) {

        if (categoryRepository.findByName(
                request.getName()
        ).isPresent()) {

            throw new RuntimeException(
                    "Category already exists"
            );
        }

        Category category = new Category();

        category.setName(
                request.getName()
        );

        category.setDescription(
                request.getDescription()
        );

        Category saved = categoryRepository.save(
                category
        );

        return mapToResponse(saved);
    }

    public List<CategoryResponse> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public CategoryResponse getCategoryById(
            Long id
    ) {

        Category category = categoryRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Category not found"
                        )
                );

        return mapToResponse(category);
    }

    public CategoryResponse updateCategory(
            Long id,
            CategoryRequest request
    ) {

        Category category = categoryRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Category not found"
                        )
                );

        category.setName(
                request.getName()
        );

        category.setDescription(
                request.getDescription()
        );

        Category updated = categoryRepository.save(
                category
        );

        return mapToResponse(updated);
    }

    public void deleteCategory(
            Long id
    ) {

        Category category = categoryRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Category not found"
                        )
                );

        categoryRepository.delete(category);
    }

    private CategoryResponse mapToResponse(
            Category category
    ) {

        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}