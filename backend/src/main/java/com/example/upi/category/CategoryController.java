package com.example.upi.category;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryResponse> getCategories(@RequestParam UUID userId,
            @RequestParam(required = false) CategoryType type) {
        return categoryService.getCategories(userId, type);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@RequestParam UUID userId,
            @Valid @RequestBody CategoryRequest request) {
        return categoryService.createCategory(userId, request);
    }

    @PutMapping("/{categoryId}")
    public CategoryResponse updateCategory(@RequestParam UUID userId,
            @PathVariable UUID categoryId, @Valid @RequestBody CategoryRequest request) {
        return categoryService.updateCategory(userId, categoryId, request);
    }

    @DeleteMapping("/{categoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@RequestParam UUID userId, @PathVariable UUID categoryId) {
        categoryService.deleteCategory(userId, categoryId);
    }
}
