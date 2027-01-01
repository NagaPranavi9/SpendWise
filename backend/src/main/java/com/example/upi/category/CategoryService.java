package com.example.upi.category;

import com.example.upi.common.DuplicateResourceException;
import com.example.upi.common.ResourceNotFoundException;
import com.example.upi.user.User;
import com.example.upi.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryService(CategoryRepository categoryRepository, UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public List<CategoryResponse> getCategories(UUID userId, CategoryType type) {
        return categoryRepository.findAllByUserIdOrderByTypeAscNameAsc(userId).stream()
                .filter(category -> type == null || category.getType() == type)
                .map(CategoryResponse::from).toList();
    }

    @Transactional
    public CategoryResponse createCategory(UUID userId, CategoryRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        String name = request.name().trim();
        if (categoryRepository.existsByUserIdAndNameIgnoreCaseAndType(userId, name, request.type())) {
            throw new DuplicateResourceException("A category with this name and type already exists");
        }
        Category category = new Category(user, name, request.type(), request.color(), request.icon());
        return CategoryResponse.from(categoryRepository.save(category));
    }

    @Transactional
    public CategoryResponse updateCategory(UUID userId, UUID categoryId, CategoryRequest request) {
        Category category = findOwnedCategory(userId, categoryId);
        String name = request.name().trim();
        if (categoryRepository.existsByUserIdAndNameIgnoreCaseAndTypeAndIdNot(
                userId, name, request.type(), categoryId)) {
            throw new DuplicateResourceException("A category with this name and type already exists");
        }
        category.update(name, request.type(), request.color(), request.icon());
        return CategoryResponse.from(category);
    }

    @Transactional
    public void deleteCategory(UUID userId, UUID categoryId) {
        categoryRepository.delete(findOwnedCategory(userId, categoryId));
    }

    private Category findOwnedCategory(UUID userId, UUID categoryId) {
        return categoryRepository.findByIdAndUserId(categoryId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }
}
